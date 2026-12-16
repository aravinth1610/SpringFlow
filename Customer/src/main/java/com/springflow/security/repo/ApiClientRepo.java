package com.springflow.security.repo;


import com.springflow.security.entity.ApiClient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ApiClientRepo extends JpaRepository<ApiClient, Long> {

    Optional<ApiClient> findByClientIdAndEnabledTrue(String clientId);
}