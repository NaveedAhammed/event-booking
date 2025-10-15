package com.event.booking.auth.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@ToString
@Entity
@Table(name = "email_verification_tokens")
public class EmailVerificationToken {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "auth_user_id", referencedColumnName = "id", nullable = false)
    private AuthUser authUser;

    @Column(nullable = false, unique = true)
    private String token;

    private boolean isUsed = false;

    private LocalDateTime expiresAt;

    private LocalDateTime createdAt;
}
