package com.indieheaven.game;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity @Table(name = "game_builds") @Getter @Setter
public class GameBuild {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long gameId;
    private String version;
    private String fileUrl;
    private String changelog;
    private LocalDateTime uploadedAt = LocalDateTime.now();
}