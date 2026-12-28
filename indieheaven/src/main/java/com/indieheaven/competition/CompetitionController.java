package com.indieheaven.competition;

import com.indieheaven.team.TeamRepository;
import com.indieheaven.user.UserRepository;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/competitions")
public class CompetitionController {
    private final CompetitionRepository competitions;
    private final ParticipantRepository participants;
    private final UserRepository users;
    private final TeamRepository teams;

    public CompetitionController(CompetitionRepository competitions, ParticipantRepository participants,
                                 UserRepository users, TeamRepository teams) {
        this.competitions = competitions;
        this.participants = participants;
        this.users = users;
        this.teams = teams;
    }

    public record NewCompetition(
            @NotBlank @Size(max = 100) String name, String description, String rules,
            @NotNull @Pattern(regexp = "GAME_JAM|TOURNAMENT|CHALLENGE") String type,
            @NotNull @Pattern(regexp = "SOLO|TEAM") String participantMode,
            @NotNull @Pattern(regexp = "GAME|SCORE|LINK") String submissionType,
            @NotNull @Pattern(regexp = "JURY|VOTING|MIXED") String evaluationType,
            @NotNull @Pattern(regexp = "POINTS|AVERAGE|BRACKET") String rankingType,
            @NotNull LocalDateTime startDate, @NotNull LocalDateTime endDate,
            @Positive Integer maxParticipants) {}

    @GetMapping
    public List<Competition> list() {
        return competitions.findAll();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Competition create(@Valid @RequestBody NewCompetition r, Authentication auth) {
        if (!r.endDate().isAfter(r.startDate())) {
            throw error(HttpStatus.BAD_REQUEST, "End must be after start");
        }
        Competition c = new Competition();
        c.setOrganizerId(userId(auth));
        c.setName(r.name());
        c.setDescription(r.description());
        c.setRules(r.rules());
        c.setType(r.type());
        c.setParticipantMode(r.participantMode());
        c.setSubmissionType(r.submissionType());
        c.setEvaluationType(r.evaluationType());
        c.setRankingType(r.rankingType());
        c.setStartDate(r.startDate());
        c.setEndDate(r.endDate());
        c.setMaxParticipants(r.maxParticipants());
        return competitions.save(c);
    }

    @PatchMapping("/{id}/next-status")
    public Competition nextStatus(@PathVariable("id") Long id, Authentication auth) {
        Competition c = find(id);
        if (!c.getOrganizerId().equals(userId(auth))) {
            throw error(HttpStatus.FORBIDDEN, "Only the organizer can do this");
        }
        c.setStatus(switch (c.getStatus()) {
            case "DRAFT" -> "OPEN";
            case "OPEN" -> "ACTIVE";
            case "ACTIVE" -> "FINISHED";
            default -> throw error(HttpStatus.CONFLICT, "Already finished");
        });
        return competitions.save(c);
    }

    @PostMapping("/{id}/join")
    @ResponseStatus(HttpStatus.CREATED)
    @Transactional
    public Participant join(@PathVariable("id") Long id,
                            @RequestParam(name = "teamId", required = false) Long teamId,
                            Authentication auth) {
        Competition c = find(id);
        if (!c.getStatus().equals("OPEN")) {
            throw error(HttpStatus.CONFLICT, "Registration is closed");
        }
        if (c.getMaxParticipants() != null
                && participants.countByCompetitionId(id) >= c.getMaxParticipants()) {
            throw error(HttpStatus.CONFLICT, "Competition is full");
        }
        Participant p = new Participant();
        p.setCompetitionId(id);
        if (c.getParticipantMode().equals("SOLO")) {
            p.setUserId(userId(auth));
        } else {
            if (teamId == null) throw error(HttpStatus.BAD_REQUEST, "teamId is required");
            var team = teams.findById(teamId)
                    .orElseThrow(() -> error(HttpStatus.NOT_FOUND, "No such team"));
            if (!team.getCreatedBy().equals(userId(auth))) {
                throw error(HttpStatus.FORBIDDEN, "Only the team owner can join");
            }
            p.setTeamId(teamId);
        }
        return participants.save(p);
    }

    private Competition find(Long id) {
        return competitions.findById(id)
                .orElseThrow(() -> error(HttpStatus.NOT_FOUND, "No such competition"));
    }

    private Long userId(Authentication auth) {
        return users.findByUsername(auth.getName()).orElseThrow().getId();
    }

    private ResponseStatusException error(HttpStatus status, String message) {
        return new ResponseStatusException(status, message);
    }
}