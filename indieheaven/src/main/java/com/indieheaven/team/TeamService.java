package com.indieheaven.team;

import com.indieheaven.user.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class TeamService {
    private final TeamRepository teams;
    private final TeamMemberRepository members;
    private final UserRepository users;

    public TeamService(TeamRepository teams, TeamMemberRepository members, UserRepository users) {
        this.teams = teams;
        this.members = members;
        this.users = users;
    }

    @Transactional // both saves happen, or neither
    public Team create(String username, String name, String description) {
        if (teams.existsByName(name)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Name is taken");
        }
        Long userId = users.findByUsername(username).orElseThrow().getId();
        Team team = new Team();
        team.setName(name);
        team.setDescription(description);
        team.setCreatedBy(userId);
        teams.save(team);
        save(team.getId(), userId, "OWNER");
        return team;
    }

    @Transactional
    public TeamMember addMember(String username, Long teamId, Long newUserId, String role) {
        Long myId = users.findByUsername(username).orElseThrow().getId();
        Team team = teams.findById(teamId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "No such team"));
        if (!team.getCreatedBy().equals(myId)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Only the owner can add members");
        }
        if (!users.existsById(newUserId)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No such user");
        }
        if (members.existsByTeamIdAndUserId(teamId, newUserId)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Already a member");
        }
        return save(teamId, newUserId, role);
    }

    private TeamMember save(Long teamId, Long userId, String role) {
        TeamMember member = new TeamMember();
        member.setTeamId(teamId);
        member.setUserId(userId);
        member.setRole(role);
        return members.save(member);
    }
}