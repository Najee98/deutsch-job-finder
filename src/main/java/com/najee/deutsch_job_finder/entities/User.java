package com.najee.deutsch_job_finder.entities;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Entity
@Table(name = "users")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "created_at", nullable = false)
    private Instant createdAt;

    @Column(name = "last_active_at")
    private Instant lastActiveAt;

    @Column(name = "deleted_at")
    private Instant deletedAt;

    public static User create() {
        User user = new User();
        user.createdAt = Instant.now();
        return user;
    }

    public void touch() {
        this.lastActiveAt = Instant.now();
    }

    public void softDelete() {
        this.deletedAt = Instant.now();
    }
}