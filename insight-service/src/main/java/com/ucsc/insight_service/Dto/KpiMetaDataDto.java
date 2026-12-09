package com.ucsc.insight_service.Dto;

import java.math.BigDecimal;
import java.util.UUID;

public record KpiMetaDataDto(
        UUID id,
        String name,
        String description,
        String department,
        String measurementUnit,
        String reportingFrequency,
        String directionOfGood,
        String status,
        String note
) {

}
