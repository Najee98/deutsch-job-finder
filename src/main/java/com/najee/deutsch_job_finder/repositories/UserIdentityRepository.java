package com.najee.deutsch_job_finder.repositories;

import com.najee.deutsch_job_finder.entities.AuthProvider;
import com.najee.deutsch_job_finder.entities.UserIdentity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserIdentityRepository extends JpaRepository<UserIdentity, Long> {
    Optional<UserIdentity> findByProviderAndProviderUserId(AuthProvider provider, String providerUserId);
}