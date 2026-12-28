package com.indieheaven.competition;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;

@Entity @Table(name = "evaluations") @Getter @Setter
public class Evaluation {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long competitionId;
    private Long submissionId;
    private Long criterionId;
    private Long evaluatorId;
    private BigDecimal score;
}