package com.smarthealthcare.platform.controller;

import com.smarthealthcare.platform.dto.CatalogResponse;
import com.smarthealthcare.platform.service.CatalogService;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/catalog")
public class CatalogController {
    private final CatalogService catalogService;

    public CatalogController(CatalogService catalogService) {
        this.catalogService = catalogService;
    }

    @GetMapping("/specialties")
    public List<CatalogResponse> specialties() {
        return catalogService.specialties();
    }

    @GetMapping("/test-types")
    public List<CatalogResponse> testTypes() {
        return catalogService.testTypes();
    }
}
