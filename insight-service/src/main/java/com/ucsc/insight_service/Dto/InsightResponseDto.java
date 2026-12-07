package com.ucsc.insight_service.Dto;

import com.ucsc.insight_service.Dto.Enum.InsightType;

import java.time.LocalDateTime;
import java.util.UUID;

public record InsightResponseDto(

        UUID kpiId,
        UUID id,
        InsightType insightType,
        String description,
        double relevanceScore,
        LocalDateTime createdAt
) {
}
