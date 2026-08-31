package com.najee.deutsch_job_finder.repositories;

import com.najee.deutsch_job_finder.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
}