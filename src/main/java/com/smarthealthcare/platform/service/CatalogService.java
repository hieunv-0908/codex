package com.smarthealthcare.platform.service;

import com.smarthealthcare.platform.dto.CatalogResponse;
import com.smarthealthcare.platform.repository.SpecialtyRepository;
import com.smarthealthcare.platform.repository.TestTypeRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class CatalogService {
    private final SpecialtyRepository specialtyRepository;
    private final TestTypeRepository testTypeRepository;

    public CatalogService(SpecialtyRepository specialtyRepository, TestTypeRepository testTypeRepository) {
        this.specialtyRepository = specialtyRepository;
        this.testTypeRepository = testTypeRepository;
    }

    public List<CatalogResponse> specialties() {
        return specialtyRepository.findAll().stream()
                .map(specialty -> new CatalogResponse(specialty.getId(), specialty.getName(), specialty.getDescription()))
                .toList();
    }

    public List<CatalogResponse> testTypes() {
        return testTypeRepository.findAll().stream()
                .map(testType -> new CatalogResponse(testType.getId(), testType.getName(), testType.getDescription()))
                .toList();
    }
}
