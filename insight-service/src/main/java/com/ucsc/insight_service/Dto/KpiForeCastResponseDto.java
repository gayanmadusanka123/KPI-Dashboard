package com.ucsc.insight_service.Dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

public record KpiForeCastResponseDto(
        UUID kpiId,
        LocalDate forecastDate,
        BigDecimal forecastValue,
        BigDecimal lowerBound,
        BigDecimal upperBound,
        String modelName,
        LocalDateTime generatedAt
) {


}
