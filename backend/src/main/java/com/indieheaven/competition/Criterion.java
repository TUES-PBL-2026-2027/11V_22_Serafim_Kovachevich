package com.indieheaven.competition;

import jakarta.persistence.*;
import lombok.*;

@Entity @Table(name = "evaluation_criteria") @Getter @Setter
public class Criterion {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long competitionId;
    private String name;
    private Integer maxScore;
}