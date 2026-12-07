package com.ucsc.insight_service.Dto;

import com.ucsc.insight_service.Dto.Enum.DataConfidence;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

public record ActualHistoryDto(
        UUID id,
        UUID kpiId,
        UUID periodId,
        LocalDate periodStart,
        LocalDate periodEnd,
        String periodLabel,
        Integer periodSequence,
        BigDecimal actualValue,
        DataConfidence dataConfidence,
        LocalDateTime createdAt,
        LocalDateTime updatedAt

) {
}
