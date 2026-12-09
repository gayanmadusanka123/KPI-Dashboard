package com.ucsc.insight_service.Dto;

import com.ucsc.insight_service.Dto.Enum.AnomalySeverity;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public record AnomalyResultDto(
        UUID kpiId,
        UUID actualId,
        LocalDate periodStart,
        LocalDate periodEnd,
        BigDecimal actualValue,
        BigDecimal expectedValue,
        BigDecimal lowerBound,
        BigDecimal upperbound,
        double zScore,
        boolean zScoreAnomaly,
        boolean iqrAnomaly,
        boolean forecastDeviation,
        AnomalySeverity severity,
        String explanation
) {
}
