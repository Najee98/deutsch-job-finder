package com.najee.deutsch_job_finder.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;

@Entity
@Table(name = "jobs")
@Getter
@NoArgsConstructor(access = lombok.AccessLevel.PROTECTED) // JPA needs it, nobody else should use it
@AllArgsConstructor
public class Job {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "ref_number", nullable = false, unique = true)
    private String refNumber;

    @Column(nullable = false)
    private String title;

    private String company;
    private String city;

    @Column(name = "postal_code")
    private String postalCode;

    private String region;
    private Double latitude;
    private Double longitude;

    @Column(name = "main_profession")
    private String mainProfession;

    @JdbcTypeCode(SqlTypes.ARRAY)
    @Column(name = "related_professions", columnDefinition = "text[]")
    private String[] relatedProfessions;

    @Column(name = "remote_possible")
    private Boolean remotePossible;

    @Column(name = "full_time")
    private Boolean fullTime;

    @Column(name = "salary_from")
    private BigDecimal salaryFrom;

    @Column(name = "salary_to")
    private BigDecimal salaryTo;

    @Column(name = "first_published")
    private LocalDate firstPublished;

    @Column(columnDefinition = "text")
    private String description;

    @Column(name = "created_at", nullable = false)
    private Instant createdAt;

    public Job(String refNumber, String title, String company, String city, String postalCode,
               String region, Double latitude, Double longitude, String mainProfession,
               String[] relatedProfessions, Boolean remotePossible, Boolean fullTime,
               BigDecimal salaryFrom, BigDecimal salaryTo, LocalDate firstPublished, String description) {
        this.refNumber = refNumber;
        this.title = title;
        this.company = company;
        this.city = city;
        this.postalCode = postalCode;
        this.region = region;
        this.latitude = latitude;
        this.longitude = longitude;
        this.mainProfession = mainProfession;
        this.relatedProfessions = relatedProfessions;
        this.remotePossible = remotePossible;
        this.fullTime = fullTime;
        this.salaryFrom = salaryFrom;
        this.salaryTo = salaryTo;
        this.firstPublished = firstPublished;
        this.description = description;
        this.createdAt = Instant.now();
    }
}
