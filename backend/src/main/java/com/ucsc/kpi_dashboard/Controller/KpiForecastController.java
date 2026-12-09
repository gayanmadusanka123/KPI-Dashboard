package com.ucsc.kpi_dashboard.Controller;

import com.ucsc.kpi_dashboard.Payload.Dto.KpiForecastRequestDto;
import com.ucsc.kpi_dashboard.Payload.Dto.KpiForecastResponseDto;
import com.ucsc.kpi_dashboard.Service.KpiForecastService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/forecasts")
@RequiredArgsConstructor
public class KpiForecastController {

    private final KpiForecastService kpiForecastService;

    @PostMapping("/batch")
    public ResponseEntity<Void> saveForecasts(
            @RequestBody List<KpiForecastRequestDto> requestDtos){

        kpiForecastService.saveForecasts(requestDtos);

        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{kpiId}")
    public ResponseEntity<List<KpiForecastResponseDto>> getForecastsByKpiId(
            @PathVariable UUID kpiId){

        return ResponseEntity.ok(kpiForecastService.getForecastsByKpiId(kpiId));
    }
}
