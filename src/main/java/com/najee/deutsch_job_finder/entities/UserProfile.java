package com.najee.deutsch_job_finder.entities;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Entity
@Table(name = "user_profiles")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class UserProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;

    @Column(name = "skills_text", nullable = false, columnDefinition = "text")
    private String skillsText;

    @Column(name = "experience_level")
    private String experienceLevel;

    // embedding VECTOR(n) column deferred to step 4 — same call as Job.embedding

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    public UserProfile(User user, String skillsText, String experienceLevel) {
        this.user = user;
        this.skillsText = skillsText;
        this.experienceLevel = experienceLevel;
        this.updatedAt = Instant.now();
    }

    public void updateSkills(String skillsText, String experienceLevel) {
        this.skillsText = skillsText;
        this.experienceLevel = experienceLevel;
        this.updatedAt = Instant.now();
    }
}