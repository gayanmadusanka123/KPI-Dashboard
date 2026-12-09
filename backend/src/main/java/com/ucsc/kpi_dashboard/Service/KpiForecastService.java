package com.ucsc.kpi_dashboard.Service;

import com.ucsc.kpi_dashboard.Model.KpiForecast;
import com.ucsc.kpi_dashboard.Payload.Dto.KpiForecastRequestDto;
import com.ucsc.kpi_dashboard.Payload.Dto.KpiForecastResponseDto;

import java.util.List;
import java.util.UUID;

public interface KpiForecastService {
    List<KpiForecast> saveForecasts(List<KpiForecastRequestDto> requestDtos);

    List<KpiForecastResponseDto> getForecastsByKpiId(UUID kpiId);
}
