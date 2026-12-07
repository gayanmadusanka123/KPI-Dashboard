package com.ucsc.insight_service.Dto;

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
        BigDecimal zScore,
        boolean zScoreAnomaly,
        boolean iqrAnomaly,
        boolean forecastDeviation
) {
}
