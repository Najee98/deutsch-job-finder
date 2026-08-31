package com.najee.deutsch_job_finder.entities;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Entity
@Table(name = "user_search_preferences")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class UserSearchPreference {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(nullable = false)
    private String city;

    @Column(name = "radius_km")
    private Integer radiusKm;

    @Column(name = "remote_ok", nullable = false)
    private Boolean remoteOk;

    @Column(nullable = false)
    private Boolean active;

    @Column(name = "created_at", nullable = false)
    private Instant createdAt;

    public UserSearchPreference(User user, String city, Integer radiusKm, Boolean remoteOk) {
        this.user = user;
        this.city = city;
        this.radiusKm = radiusKm;
        this.remoteOk = remoteOk;
        this.active = true;
        this.createdAt = Instant.now();
    }

    public void deactivate() {
        this.active = false;
    }
}