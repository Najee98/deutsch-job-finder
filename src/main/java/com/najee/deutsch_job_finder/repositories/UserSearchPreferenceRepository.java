package com.najee.deutsch_job_finder.repositories;

import com.najee.deutsch_job_finder.entities.UserSearchPreference;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserSearchPreferenceRepository extends JpaRepository<UserSearchPreference, Long> {
    List<UserSearchPreference> findByUserIdAndActiveTrue(Long userId);
    List<UserSearchPreference> findByActiveTrue();
}