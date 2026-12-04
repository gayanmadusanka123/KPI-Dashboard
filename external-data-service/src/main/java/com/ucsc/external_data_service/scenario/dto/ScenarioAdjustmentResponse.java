package com.ucsc.external_data_service.scenario.dto;

public record ScenarioAdjustmentResponse (
        String indicatorCode,
        String adjustmentType,
        Double adjustmentValue,
        String unit
){}


