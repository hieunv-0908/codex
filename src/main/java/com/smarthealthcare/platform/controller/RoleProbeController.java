package com.smarthealthcare.platform.controller;

import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RoleProbeController {
    @GetMapping("/api/patient/home")
    public Map<String, String> patientHome() {
        return Map.of("area", "patient");
    }

    @GetMapping("/api/doctor/home")
    public Map<String, String> doctorHome() {
        return Map.of("area", "doctor");
    }
}
