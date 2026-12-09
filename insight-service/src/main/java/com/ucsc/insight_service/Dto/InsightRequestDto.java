package com.ucsc.insight_service.Dto;

import com.ucsc.insight_service.Dto.Enum.InsightType;

import java.util.UUID;

public record InsightRequestDto(
        UUID kpiId,
        String kpiName,
        InsightType insightType,
        String analyticalFinding,
        String context
) {
}
