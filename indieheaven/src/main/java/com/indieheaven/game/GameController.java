package com.indieheaven.game;

import com.indieheaven.team.TeamMemberRepository;
import com.indieheaven.user.UserRepository;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/games")
public class GameController {
    private final GameRepository games;
    private final GameBuildRepository builds;
    private final UserRepository users;
    private final TeamMemberRepository members;

    public GameController(GameRepository games, GameBuildRepository builds,
                          UserRepository users, TeamMemberRepository members) {
        this.games = games;
        this.builds = builds;
        this.users = users;
        this.members = members;
    }

    public record NewGame(@NotBlank @Size(max = 150) String title, String description,
                          @PositiveOrZero BigDecimal price, Long teamId) {}
    public record NewBuild(@NotBlank @Size(max = 30) String version,
                           @NotBlank String fileUrl, String changelog) {}

    @GetMapping
    public List<Game> search(@RequestParam(name = "q", defaultValue = "") String q) {
        return games.findByTitleContainingIgnoreCase(q);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Game create(@Valid @RequestBody NewGame r, Authentication auth) {
        Long userId = userId(auth);
        if (r.teamId() != null && !members.existsByTeamIdAndUserId(r.teamId(), userId)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "You are not in this team");
        }
        Game game = new Game();
        game.setOwnerId(userId);
        game.setTeamId(r.teamId());
        game.setTitle(r.title());
        game.setDescription(r.description());
        if (r.price() != null) game.setPrice(r.price());
        return games.save(game);
    }

    @PostMapping("/{id}/builds")
    @ResponseStatus(HttpStatus.CREATED)
    public GameBuild addBuild(@PathVariable("id") Long id, @Valid @RequestBody NewBuild r,
                              Authentication auth) {
        Long userId = userId(auth);
        Game game = games.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "No such game"));
        boolean teammate = game.getTeamId() != null
                && members.existsByTeamIdAndUserId(game.getTeamId(), userId);
        if (!game.getOwnerId().equals(userId) && !teammate) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Not your game");
        }
        if (builds.existsByGameIdAndVersion(id, r.version())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Version already exists");
        }
        GameBuild build = new GameBuild();
        build.setGameId(id);
        build.setVersion(r.version());
        build.setFileUrl(r.fileUrl());
        build.setChangelog(r.changelog());
        return builds.save(build);
    }

    @GetMapping("/{id}/builds")
    public List<GameBuild> versions(@PathVariable("id") Long id) {
        return builds.findByGameIdOrderByUploadedAtDesc(id);
    }

    private Long userId(Authentication auth) {
        return users.findByUsername(auth.getName()).orElseThrow().getId();
    }
}