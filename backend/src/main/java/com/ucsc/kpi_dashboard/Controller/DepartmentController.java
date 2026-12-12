package com.ucsc.kpi_dashboard.Controller;

import com.ucsc.kpi_dashboard.Domain.DepartmentType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/departments")
public class DepartmentController {

    @GetMapping
    public ResponseEntity<DepartmentType[]> getDepartments() {
        return ResponseEntity.ok(DepartmentType.values());
    }
}