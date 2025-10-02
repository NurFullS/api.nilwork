package com.back.workback.repository;

import com.back.workback.model.Auth;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AuthRepository extends JpaRepository<Auth, Long> {
    boolean existsByEmail(String email);

    Optional<Auth> findByUsername(String username);
    Optional<Auth> findByEmail(String email);
    Auth findByRefreshToken(String refreshToken);
}