package com.najee.deutsch_job_finder.repositories;

import com.najee.deutsch_job_finder.entities.Job;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface JobRepository extends JpaRepository<Job, Long> {
    Optional<Job> findByRefNumber(String refNumber);
    boolean existsByRefNumber(String refNumber);
}