package com.indieheaven.competition;

import jakarta.persistence.*;
import lombok.*;

@Entity @Table(name = "competition_participants") @Getter @Setter
public class Participant {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long competitionId;
    private Long userId;
    private Long teamId;
}