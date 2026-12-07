package com.ucsc.insight_service.Dto;

import java.util.UUID;

public record CorrelationResultDto(
        UUID firstKpiId,
        UUID secondKpiId,
        double pearsonCoefficient,
        double spearmanCoefficient,
        double pValue,
        boolean statisticallySignificant
) {
}
