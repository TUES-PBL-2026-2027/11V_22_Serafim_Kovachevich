package com.indieheaven.user;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity                  
@Table(name = "users")
@Getter @Setter
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String username;
    private String email;
    private String passwordHash;
    private LocalDateTime createdAt = LocalDateTime.now();
}