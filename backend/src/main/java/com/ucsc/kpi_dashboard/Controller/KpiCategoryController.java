package com.ucsc.kpi_dashboard.Controller;

import com.ucsc.kpi_dashboard.Domain.KpiCategory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/kpi-categories")
public class KpiCategoryController {

    @GetMapping
    public ResponseEntity<KpiCategory[]> getCategories() {
        return ResponseEntity.ok(KpiCategory.values());
    }
}