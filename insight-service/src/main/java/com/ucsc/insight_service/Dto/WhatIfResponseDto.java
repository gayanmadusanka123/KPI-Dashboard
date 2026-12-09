package com.ucsc.insight_service.Dto;

import java.math.BigDecimal;
import java.util.UUID;

public record WhatIfResponseDto(
        UUID kpiId,
        BigDecimal simulatedValue
) {
}
