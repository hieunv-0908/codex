package com.smarthealthcare.platform;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.httpBasic;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.smarthealthcare.platform.entity.Role;
import com.smarthealthcare.platform.repository.UserRepository;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

@SpringBootTest
@AutoConfigureMockMvc
class CoreRequirementsIntegrationTest {
    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Test
    void registerHashesPasswordAndLoginReturnsCurrentUser() throws Exception {
        String username = "patient_core_01";
        Map<String, Object> request = new HashMap<>();
        request.put("username", username);
        request.put("password", "Patient@12345");
        request.put("role", Role.PATIENT.name());
        request.put("fullName", "Nguyễn Văn Patient");
        request.put("email", "patient@example.com");
        request.put("phone", "0900000001");

        mockMvc.perform(post("/api/auth/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.username").value(username))
                .andExpect(jsonPath("$.role").value("PATIENT"));

        String storedHash = userRepository.findByUsername(username).orElseThrow().getPasswordHash();
        assertThat(storedHash).isNotEqualTo("Patient@12345");
        assertThat(passwordEncoder.matches("Patient@12345", storedHash)).isTrue();

        mockMvc.perform(get("/api/auth/login").with(httpBasic(username, "Patient@12345")))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.fullName").value("Nguyễn Văn Patient"));
    }

    @Test
    void roleBasedAccessBlocksUsersFromWrongAreas() throws Exception {
        mockMvc.perform(get("/api/doctor/home").with(httpBasic("admin", "Admin@12345")))
                .andExpect(status().isForbidden());
        mockMvc.perform(get("/api/admin/medicines").with(httpBasic("doctor", "Doctor@12345")))
                .andExpect(status().isForbidden());
        mockMvc.perform(get("/api/doctor/home").with(httpBasic("doctor", "Doctor@12345")))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.area").value("doctor"));
    }

    @Test
    void authenticatedUserCanViewAndUpdateProfile() throws Exception {
        Map<String, Object> request = new HashMap<>();
        request.put("fullName", "Quản trị viên cập nhật");
        request.put("email", "admin.updated@example.com");
        request.put("phone", "0900000002");
        request.put("address", "Hà Nội");

        mockMvc.perform(put("/api/profile/me")
                        .with(httpBasic("admin", "Admin@12345"))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.fullName").value("Quản trị viên cập nhật"))
                .andExpect(jsonPath("$.role").value("ADMIN"));

        mockMvc.perform(get("/api/profile/me").with(httpBasic("admin", "Admin@12345")))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.address").value("Hà Nội"));
    }

    @Test
    void adminCanCrudMedicinesAndCatalogsAreSeededReadOnlyData() throws Exception {
        mockMvc.perform(get("/api/catalog/specialties").with(httpBasic("doctor", "Doctor@12345")))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").exists());
        mockMvc.perform(get("/api/catalog/test-types").with(httpBasic("doctor", "Doctor@12345")))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").exists());

        Map<String, Object> create = new HashMap<>();
        create.put("name", "Vitamin C 500mg");
        create.put("unit", "viên");
        create.put("stockQuantity", 120);
        create.put("price", new BigDecimal("2500.00"));
        create.put("description", "Bổ sung vitamin C");

        MvcResult created = mockMvc.perform(post("/api/admin/medicines")
                        .with(httpBasic("admin", "Admin@12345"))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(create)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("Vitamin C 500mg"))
                .andReturn();
        JsonNode createdJson = objectMapper.readTree(created.getResponse().getContentAsString());
        long id = createdJson.get("id").asLong();

        create.put("stockQuantity", 150);
        mockMvc.perform(put("/api/admin/medicines/{id}", id)
                        .with(httpBasic("admin", "Admin@12345"))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(create)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.stockQuantity").value(150));
    }
}
