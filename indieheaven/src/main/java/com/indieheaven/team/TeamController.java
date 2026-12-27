package com.indieheaven.team;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/teams")
public class TeamController {
    private final TeamService service;
    private final TeamMemberRepository members;

    public TeamController(TeamService service, TeamMemberRepository members) {
        this.service = service;
        this.members = members;
    }

    public record NewTeam(@NotBlank @Size(max = 100) String name, String description) {}
    public record NewMember(@NotNull Long userId, @NotBlank @Size(max = 30) String role) {}

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Team create(@Valid @RequestBody NewTeam r, Authentication auth) {
        return service.create(auth.getName(), r.name(), r.description()); // who is logged in
    }

    @PostMapping("/{id}/members")
    @ResponseStatus(HttpStatus.CREATED)
    public TeamMember add(@PathVariable Long id, @Valid @RequestBody NewMember r, Authentication auth) {
        return service.addMember(auth.getName(), id, r.userId(), r.role());
    }

    @GetMapping("/{id}/members")
    public List<TeamMember> list(@PathVariable Long id) {
        return members.findByTeamId(id);
    }
}