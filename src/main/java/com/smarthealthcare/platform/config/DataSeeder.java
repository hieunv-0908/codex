package com.smarthealthcare.platform.config;

import com.smarthealthcare.platform.entity.Medicine;
import com.smarthealthcare.platform.entity.Role;
import com.smarthealthcare.platform.entity.Specialty;
import com.smarthealthcare.platform.entity.TestType;
import com.smarthealthcare.platform.entity.User;
import com.smarthealthcare.platform.entity.UserProfile;
import com.smarthealthcare.platform.repository.MedicineRepository;
import com.smarthealthcare.platform.repository.SpecialtyRepository;
import com.smarthealthcare.platform.repository.TestTypeRepository;
import com.smarthealthcare.platform.repository.UserRepository;
import java.math.BigDecimal;
import java.util.List;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataSeeder {
    @Bean
    CommandLineRunner seedCoreData(
            SpecialtyRepository specialtyRepository,
            TestTypeRepository testTypeRepository,
            MedicineRepository medicineRepository,
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {
        return args -> {
            seedSpecialties(specialtyRepository);
            seedTestTypes(testTypeRepository);
            seedMedicines(medicineRepository);
            seedUsers(userRepository, specialtyRepository, passwordEncoder);
        };
    }

    private void seedSpecialties(SpecialtyRepository repository) {
        createSpecialty(repository, "Nội tổng quát", "Khám và điều trị bệnh nội khoa phổ biến");
        createSpecialty(repository, "Tim mạch", "Chẩn đoán và điều trị bệnh lý tim mạch");
        createSpecialty(repository, "Nhi khoa", "Chăm sóc sức khỏe trẻ em");
    }

    private void createSpecialty(SpecialtyRepository repository, String name, String description) {
        repository.findByName(name).orElseGet(() -> {
            Specialty specialty = new Specialty();
            specialty.setName(name);
            specialty.setDescription(description);
            return repository.save(specialty);
        });
    }

    private void seedTestTypes(TestTypeRepository repository) {
        createTestType(repository, "Xét nghiệm máu", "Công thức máu và chỉ số sinh hóa cơ bản");
        createTestType(repository, "Xét nghiệm nước tiểu", "Đánh giá nhiễm trùng và chức năng thận");
        createTestType(repository, "Siêu âm", "Chẩn đoán hình ảnh bằng sóng siêu âm");
    }

    private void createTestType(TestTypeRepository repository, String name, String description) {
        repository.findByName(name).orElseGet(() -> {
            TestType testType = new TestType();
            testType.setName(name);
            testType.setDescription(description);
            return repository.save(testType);
        });
    }

    private void seedMedicines(MedicineRepository repository) {
        if (repository.count() == 0) {
            Medicine paracetamol = new Medicine();
            paracetamol.setName("Paracetamol 500mg");
            paracetamol.setUnit("viên");
            paracetamol.setStockQuantity(500);
            paracetamol.setPrice(new BigDecimal("1500.00"));
            paracetamol.setDescription("Thuốc giảm đau, hạ sốt");

            Medicine oresol = new Medicine();
            oresol.setName("Oresol");
            oresol.setUnit("gói");
            oresol.setStockQuantity(200);
            oresol.setPrice(new BigDecimal("3000.00"));
            oresol.setDescription("Bù nước và điện giải");
            repository.saveAll(List.of(paracetamol, oresol));
        }
    }

    private void seedUsers(UserRepository userRepository, SpecialtyRepository specialtyRepository, PasswordEncoder passwordEncoder) {
        if (!userRepository.existsByUsername("admin")) {
            User admin = new User();
            admin.setUsername("admin");
            admin.setPasswordHash(passwordEncoder.encode("Admin@12345"));
            admin.setRole(Role.ADMIN);
            UserProfile profile = new UserProfile();
            profile.setFullName("Quản trị viên hệ thống");
            profile.setEmail("admin@smarthealthcare.local");
            admin.setProfile(profile);
            userRepository.save(admin);
        }
        if (!userRepository.existsByUsername("doctor")) {
            User doctor = new User();
            doctor.setUsername("doctor");
            doctor.setPasswordHash(passwordEncoder.encode("Doctor@12345"));
            doctor.setRole(Role.DOCTOR);
            UserProfile profile = new UserProfile();
            profile.setFullName("Bác sĩ Nguyễn Minh");
            profile.setEmail("doctor@smarthealthcare.local");
            profile.setProfessionalTitle("Thạc sĩ, Bác sĩ");
            profile.setSpecialty(specialtyRepository.findByName("Nội tổng quát").orElseThrow());
            doctor.setProfile(profile);
            userRepository.save(doctor);
        }
    }
}
