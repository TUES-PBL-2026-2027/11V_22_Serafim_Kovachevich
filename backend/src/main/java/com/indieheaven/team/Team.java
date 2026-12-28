package com.indieheaven.team;

import jakarta.persistence.*;
import lombok.*;

@Entity @Table(name = "teams") @Getter @Setter
public class Team {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String description;
    private Long createdBy;
}