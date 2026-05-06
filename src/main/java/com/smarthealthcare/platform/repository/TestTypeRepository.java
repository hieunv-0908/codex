package com.smarthealthcare.platform.repository;

import com.smarthealthcare.platform.entity.TestType;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TestTypeRepository extends JpaRepository<TestType, Long> {
    Optional<TestType> findByName(String name);
}
