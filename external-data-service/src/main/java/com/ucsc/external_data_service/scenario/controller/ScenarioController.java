package com.ucsc.external_data_service.scenario.controller;

import com.ucsc.external_data_service.scenario.dto.ScenarioPresetResponse;
import com.ucsc.external_data_service.scenario.service.ScenarioPresetService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/scenarios")
public class ScenarioController {

    private final ScenarioPresetService scenarioPresetService;

    @GetMapping
    public ResponseEntity<List<ScenarioPresetResponse>> getAllPresets(){
        return ResponseEntity.ok(scenarioPresetService.getAllPresets());
    }

    @GetMapping("/{code}")
    public ResponseEntity<ScenarioPresetResponse> getPresetByCode(
            @PathVariable String code){

        return ResponseEntity.ok(
                scenarioPresetService.getPresetByCode(code));
    }
}
