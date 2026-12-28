package com.indieheaven.competition;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity @Table(name = "submissions") @Getter @Setter
public class Submission {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long competitionId;
    private Long participantId;
    private Long gameId;
    private BigDecimal score;
    private String link;
    private LocalDateTime submittedAt = LocalDateTime.now();
}