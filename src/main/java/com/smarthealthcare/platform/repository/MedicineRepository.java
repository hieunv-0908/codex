package com.smarthealthcare.platform.repository;

import com.smarthealthcare.platform.entity.Medicine;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MedicineRepository extends JpaRepository<Medicine, Long> {
    boolean existsByNameIgnoreCase(String name);
    Optional<Medicine> findByNameIgnoreCase(String name);
}
