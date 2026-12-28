package com.indieheaven.user;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final UserRepository users;
    private final PasswordEncoder encoder;

    public AuthController(UserRepository users, PasswordEncoder encoder) {
        this.users = users;
        this.encoder = encoder;
    }

    public record Register(@NotBlank @Size(max = 50) String username,
                            @NotBlank @Email String email,
                            @NotBlank @Size(min = 8, max = 72) String password) {}

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public String register(@Valid @RequestBody Register r) {
        if (users.existsByUsernameOrEmail(r.username(), r.email())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "User already exists");
        }
        User u = new User();
        u.setUsername(r.username());
        u.setEmail(r.email());
        u.setPasswordHash(encoder.encode(r.password()));
        users.save(u);
        return "Registered " + u.getUsername();
    }
}