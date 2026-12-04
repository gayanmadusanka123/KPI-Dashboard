package com.ucsc.external_data_service.Dto;

import com.ucsc.external_data_service.Entity.ObservationFrequency;

import java.time.LocalDate;

public record ExternalDataIndicatorResponse(
        String provider,
        String indicatorCode,
        String indicatorName,
        String countryCode,
        LocalDate observationDate,
        Double value,
        String unit,
        String source,
        ObservationFrequency frequency
) {


}
