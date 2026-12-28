package com.indieheaven.game;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity @Table(name = "games") @Getter @Setter
public class Game {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long ownerId;
    private Long teamId;
    private String title;
    private String description;
    private BigDecimal price = BigDecimal.ZERO;
    private LocalDateTime createdAt = LocalDateTime.now();
}   