package com.indieheaven.competition;

import com.indieheaven.game.GameRepository;
import com.indieheaven.team.TeamMemberRepository;
import com.indieheaven.user.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.math.BigDecimal;
import java.util.*;

@RestController
@RequestMapping("/api/competitions/{id}")
public class JudgingController {
    private final CompetitionRepository competitions;
    private final ParticipantRepository participants;
    private final SubmissionRepository submissions;
    private final CriterionRepository criteria;
    private final EvaluationRepository evaluations;
    private final GameRepository games;
    private final UserRepository users;
    private final TeamMemberRepository members;

    public JudgingController(CompetitionRepository competitions, ParticipantRepository participants, SubmissionRepository submissions, CriterionRepository criteria, EvaluationRepository evaluations, GameRepository games, UserRepository users, TeamMemberRepository members) {
        this.competitions = competitions;
        this.participants = participants;
        this.submissions = submissions;
        this.criteria = criteria;
        this.evaluations = evaluations;
        this.games = games;
        this.users = users;
        this.members = members;
    }

    public record NewCriterion(String name, Integer maxScore) {}
    public record NewSubmission(Long participantId, Long gameId, BigDecimal score, String link) {}
    public record NewEvaluation(Long submissionId, Long criterionId, BigDecimal score) {}
    public record Standing(Long participantId, Long submissionId, double total) {}

    @PostMapping("/criteria")
    public Criterion addCriterion(@PathVariable("id") Long id, @RequestBody NewCriterion r, Authentication auth) {
        Competition c = find(id);
        check(c.getOrganizerId().equals(userId(auth)), "Only the organizer");
        check(c.getStatus().equals("DRAFT") || c.getStatus().equals("OPEN"), "Already started");
        check(r.name() != null && r.maxScore() != null && r.maxScore() > 0, "Invalid criterion");
        Criterion k = new Criterion();
        k.setCompetitionId(id);
        k.setName(r.name());
        k.setMaxScore(r.maxScore());
        return criteria.save(k);
    }

    @PostMapping("/submissions")
    public Submission submit(@PathVariable("id") Long id, @RequestBody NewSubmission r, Authentication auth) {
        Competition c = find(id);
        check(c.getStatus().equals("ACTIVE"), "Competition is not active");
        Long me = userId(auth);
        Participant p = participants.findById(r.participantId()).orElseThrow();
        check(p.getCompetitionId().equals(id) && isMine(p, me), "Not your registration");

        Submission s = new Submission();
        s.setCompetitionId(id);
        s.setParticipantId(p.getId());
        switch (c.getSubmissionType()) {
            case "GAME" -> {
                var game = games.findById(r.gameId()).orElseThrow();
                check(game.getOwnerId().equals(me)
                        || (p.getTeamId() != null && p.getTeamId().equals(game.getTeamId())),
                        "Not your game");
                s.setGameId(game.getId());
            }
            case "SCORE" -> {
                check(r.score() != null, "Score is required");
                s.setScore(r.score());
            }
            default -> {
                check(r.link() != null && !r.link().isBlank(), "Link is required");
                s.setLink(r.link());
            }
        }
        return submissions.save(s);
    }

    @PutMapping("/evaluations")
    public Evaluation evaluate(@PathVariable("id") Long id, @RequestBody NewEvaluation r, Authentication auth) {
        Competition c = find(id);
        check(c.getStatus().equals("ACTIVE"), "Competition is not active");
        Long me = userId(auth);
        Submission s = submissions.findById(r.submissionId()).orElseThrow();
        Criterion k = criteria.findById(r.criterionId()).orElseThrow();
        check(s.getCompetitionId().equals(id) && k.getCompetitionId().equals(id), "Wrong competition");

        boolean jury = !c.getEvaluationType().equals("VOTING") && c.getOrganizerId().equals(me);
        boolean voter = !c.getEvaluationType().equals("JURY")
                && participants.findByCompetitionId(id).stream().anyMatch(p -> isMine(p, me));
        check(jury || voter, "You cannot vote here");
        Participant author = participants.findById(s.getParticipantId()).orElseThrow();
        check(!isMine(author, me), "You cannot rate yourself");
        check(r.score() != null && r.score().signum() >= 0
                && r.score().intValue() <= k.getMaxScore(), "Score out of range");

        Evaluation e = evaluations
                .findBySubmissionIdAndCriterionIdAndEvaluatorId(s.getId(), k.getId(), me)
                .orElseGet(Evaluation::new);
        e.setCompetitionId(id);
        e.setSubmissionId(s.getId());
        e.setCriterionId(k.getId());
        e.setEvaluatorId(me);
        e.setScore(r.score());
        return evaluations.save(e);
    }

    @GetMapping("/leaderboard")
    public List<Standing> leaderboard(@PathVariable("id") Long id) {
        Competition c = find(id);
        check(c.getStatus().equals("FINISHED"), "Not finished yet");
        List<Evaluation> all = evaluations.findByCompetitionId(id);
        return submissions.findByCompetitionId(id).stream()
                .map(s -> new Standing(s.getParticipantId(), s.getId(),
                        c.getSubmissionType().equals("SCORE")
                                ? s.getScore().doubleValue()
                                : all.stream()
                                    .filter(e -> e.getSubmissionId().equals(s.getId()))
                                    .mapToDouble(e -> e.getScore().doubleValue())
                                    .average().orElse(0)))
                .sorted(Comparator.comparingDouble(Standing::total).reversed())
                .toList();
    }

    private boolean isMine(Participant p, Long userId) {
        return userId.equals(p.getUserId())
                || (p.getTeamId() != null && members.existsByTeamIdAndUserId(p.getTeamId(), userId));
    }

    private Competition find(Long id) {
        return competitions.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    private Long userId(Authentication auth) {
        return users.findByUsername(auth.getName()).orElseThrow().getId();
    }

    private void check(boolean ok, String message) {
        if (!ok) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, message);
    }
}