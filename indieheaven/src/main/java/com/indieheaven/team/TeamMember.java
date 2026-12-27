package com.indieheaven.team;

import jakarta.persistence.*;
import lombok.*;
import java.io.Serializable;

@Entity @Table(name = "team_members") @Getter @Setter
@IdClass(TeamMember.Key.class)
public class TeamMember {
    @Id private Long teamId;
    @Id private Long userId;
    private String role;

    @Data
    public static class Key implements Serializable {
        private Long teamId;
        private Long userId;
    }
}