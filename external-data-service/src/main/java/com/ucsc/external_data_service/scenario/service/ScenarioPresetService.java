package com.ucsc.external_data_service.scenario.service;

import com.ucsc.external_data_service.scenario.dto.ScenarioAdjustmentResponse;
import com.ucsc.external_data_service.scenario.dto.ScenarioPresetResponse;
import com.ucsc.external_data_service.scenario.entity.ScenarioPreset;
import com.ucsc.external_data_service.scenario.repository.ScenarioIndicatorAdjustmentRepository;
import com.ucsc.external_data_service.scenario.repository.ScenarioPresetRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Locale;

@Service
@RequiredArgsConstructor
public class ScenarioPresetService {

    private final ScenarioPresetRepository presetRepository;
    private final ScenarioIndicatorAdjustmentRepository adjustmentRepository;

    @Transactional(readOnly = true)
    public List<ScenarioPresetResponse> getAllPresets() {

        return presetRepository.findByEnabledTrueOrderByIdAsc()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public ScenarioPresetResponse getPresetByCode(String code) {

        ScenarioPreset preset = presetRepository
                .findByCodeAndEnabledTrue(code.toUpperCase())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Scenario preset not found: " + code
                ));

        return mapToResponse(preset);
    }

    private ScenarioPresetResponse mapToResponse(ScenarioPreset preset) {

        List<ScenarioAdjustmentResponse> adjustments =
                adjustmentRepository.findByScenarioPreset_Id(preset.getId())
                        .stream()
                        .map(adjustment -> new ScenarioAdjustmentResponse(
                                adjustment.getIndicatorCode(),
                                adjustment.getAdjustmentType().name(),
                                adjustment.getAdjustmentValue(),
                                adjustment.getUnit()
                        ))
                        .toList();

        return  new ScenarioPresetResponse(
                preset.getId(),
                preset.getCode(),
                preset.getName(),
                preset.getDescription(),
                adjustments
        );
    }
}
