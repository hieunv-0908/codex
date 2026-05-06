package com.smarthealthcare.platform.service;

import com.smarthealthcare.platform.dto.MedicineRequest;
import com.smarthealthcare.platform.dto.MedicineResponse;
import com.smarthealthcare.platform.entity.Medicine;
import com.smarthealthcare.platform.exception.BadRequestException;
import com.smarthealthcare.platform.exception.ResourceNotFoundException;
import com.smarthealthcare.platform.repository.MedicineRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class MedicineService {
    private final MedicineRepository medicineRepository;

    public MedicineService(MedicineRepository medicineRepository) {
        this.medicineRepository = medicineRepository;
    }

    public List<MedicineResponse> findAll() {
        return medicineRepository.findAll().stream().map(this::toResponse).toList();
    }

    public MedicineResponse findById(Long id) {
        return toResponse(requireMedicine(id));
    }

    @Transactional
    public MedicineResponse create(MedicineRequest request) {
        if (medicineRepository.existsByNameIgnoreCase(request.name())) {
            throw new BadRequestException("Medicine name already exists");
        }
        Medicine medicine = new Medicine();
        apply(medicine, request);
        return toResponse(medicineRepository.save(medicine));
    }

    @Transactional
    public MedicineResponse update(Long id, MedicineRequest request) {
        Medicine medicine = requireMedicine(id);
        medicineRepository.findByNameIgnoreCase(request.name())
                .filter(existing -> !existing.getId().equals(id))
                .ifPresent(existing -> { throw new BadRequestException("Medicine name already exists"); });
        apply(medicine, request);
        return toResponse(medicine);
    }

    @Transactional
    public void delete(Long id) {
        Medicine medicine = requireMedicine(id);
        medicineRepository.delete(medicine);
    }

    private Medicine requireMedicine(Long id) {
        return medicineRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Medicine was not found"));
    }

    private void apply(Medicine medicine, MedicineRequest request) {
        medicine.setName(request.name().trim());
        medicine.setUnit(request.unit().trim());
        medicine.setStockQuantity(request.stockQuantity());
        medicine.setPrice(request.price());
        medicine.setDescription(request.description());
    }

    private MedicineResponse toResponse(Medicine medicine) {
        return new MedicineResponse(
                medicine.getId(),
                medicine.getName(),
                medicine.getUnit(),
                medicine.getStockQuantity(),
                medicine.getPrice(),
                medicine.getDescription());
    }
}
