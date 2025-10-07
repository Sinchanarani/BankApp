package com.ofss.model;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface OfssUserRepository extends JpaRepository<OfssUser, Long> {
    Optional<OfssUser> findByUsername(String username);
}
