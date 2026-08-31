package com.najee.deutsch_job_finder.entities;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Entity
@Table(name = "job_matches")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class JobMatch {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "job_id", nullable = false)
    private Job job;

    @Column(name = "similarity_score")
    private Double similarityScore;

    @Column(name = "sent_at", nullable = false)
    private Instant sentAt;

    public JobMatch(User user, Job job, Double similarityScore) {
        this.user = user;
        this.job = job;
        this.similarityScore = similarityScore;
        this.sentAt = Instant.now();
    }
}