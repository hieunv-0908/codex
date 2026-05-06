package com.smarthealthcare.platform.repository;

import com.smarthealthcare.platform.entity.Specialty;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SpecialtyRepository extends JpaRepository<Specialty, Long> {
    Optional<Specialty> findByName(String name);
}
