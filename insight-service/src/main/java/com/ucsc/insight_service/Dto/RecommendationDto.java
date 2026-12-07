package com.ucsc.insight_service.Dto;

import java.util.UUID;

public record RecommendationDto(
        UUID kpiId,
        String recommendation,
        String reason,
        String priority
) {
}
