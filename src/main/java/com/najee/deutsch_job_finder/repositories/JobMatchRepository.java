package com.najee.deutsch_job_finder.repositories;

import com.najee.deutsch_job_finder.entities.JobMatch;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JobMatchRepository extends JpaRepository<JobMatch, Long> {
    boolean existsByUserIdAndJobId(Long userId, Long jobId);
}