package com.ucsc.external_data_service.scenario.dto;

import java.util.List;

public record ScenarioPresetResponse (
        Long id,
        String code,
        String name,
        String description,
        List<ScenarioAdjustmentResponse> adjustments
){
}
