package com.ucsc.kpi_dashboard.Payload.Dto;

import java.util.UUID;

public record KpiMetaDataDto(
        UUID id,
        String kpiCode,
        String name,
        String description,
        String category,
        String department,
        String measurementUnit,
        String reportingFrequency,
        String directionOfGood,
        String status,
        String notes

) {
}
