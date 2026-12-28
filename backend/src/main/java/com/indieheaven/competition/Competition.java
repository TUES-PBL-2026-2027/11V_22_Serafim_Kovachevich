package com.indieheaven.competition;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity @Table(name = "competitions") @Getter @Setter
public class Competition {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long organizerId;
    private String name;
    private String description;
    private String rules;
    private String type;
    private String participantMode;
    private String submissionType;
    private String evaluationType;
    private String rankingType;
    private LocalDateTime startDate;
    private LocalDateTime endDate;
    private String status = "DRAFT";
    private Integer maxParticipants;
}