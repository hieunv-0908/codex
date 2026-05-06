package com.smarthealthcare.platform.repository;

import com.smarthealthcare.platform.entity.User;
import java.util.Optional;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
    boolean existsByUsername(String username);

    @EntityGraph(attributePaths = {"profile", "profile.specialty"})
    Optional<User> findWithProfileByUsername(String username);

    Optional<User> findByUsername(String username);
}
