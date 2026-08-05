package com.najee.deutsch_job_finder.repositories;

import com.najee.deutsch_job_finder.entities.Job;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface JobRepository extends JpaRepository<Job, Long> {
    Optional<Job> findByRefNumber(String refNumber);
    boolean existsByRefNumber(String refNumber);
}