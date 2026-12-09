package com.ucsc.external_data_service.Connector;

import com.ucsc.external_data_service.Dto.ExternalDataIndicatorResponse;
import com.ucsc.external_data_service.Entity.ObservationFrequency;
import com.ucsc.external_data_service.Exception.ExternalDataException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

@Component
@Slf4j
public class FredConnector implements ExternalDataConnector {

    private final RestClient restClient;
    private final ObjectMapper objectMapper;

    private final String apiKey;

    public FredConnector(
            RestClient restClient,
            ObjectMapper objectMapper,
            @Value("${external-data-service.fred.api-key:}")
            String apiKey) {
        this.restClient = restClient;
        this.objectMapper = objectMapper;
        this.apiKey = apiKey;
    }


    @Override
    public String provider() {
        return "FRED";
    }

    @Override
    public List<ExternalDataIndicatorResponse> getData(
            String indicatorCode,
            String countryCode,
            LocalDate startDate,
            LocalDate endDate) {

        if (apiKey == null || apiKey.isBlank()) {
            throw new ExternalDataException(
                    "FRED API key is not configured"
            );

        }

        try {
            JsonNode metadata = fetchSeriesMetadata(indicatorCode);

            String response = restClient
                    .get()
                    .uri(uriBuilder -> uriBuilder
                            .scheme("https")
                            .host("api.stlouisfed.org")
                            .path("/fred/series/observations")
                            .queryParam(
                                    "series_id",
                                    indicatorCode
                            )
                            .queryParam("api_key", apiKey)
                            .queryParam("file_type", "json")
                            .queryParam(
                                    "observation_start",
                                    startDate
                            )
                            .queryParam(
                                    "observation_end",
                                    endDate
                            )
                            .build()
                    )
                    .retrieve()
                    .body(String.class);

            return parseResponse(
                    response,
                    indicatorCode,
                    countryCode,
                    metadata
            );
        } catch (Exception e) {

            log.error(
                    "FRED request failed for series {} and country {}",
                    indicatorCode,
                    countryCode,
                    e
            );

            throw new ExternalDataException(
                    "FRED request failed for series " +
                            indicatorCode, e
            );
        }
    }

    private ObservationFrequency mapFrequency(
            String shortCode,
            String fullFrequency
    ){
        String code = shortCode == null ? "" : shortCode.trim().toUpperCase();

        return switch (code){
            case "D" -> ObservationFrequency.DAILY;
            case "W" -> ObservationFrequency.WEEKLY;
            case "BW" -> ObservationFrequency.BIWEEKLY;
            case "M" -> ObservationFrequency.MONTHLY;
            case "Q" -> ObservationFrequency.QUARTERLY;
            case "SA" -> ObservationFrequency.SEMIANNUAL;
            case "A" -> ObservationFrequency.ANNUAL;

            default -> {
                String frequency = fullFrequency == null ? "" : fullFrequency.toLowerCase();

                if(frequency.contains("daily")){
                    yield ObservationFrequency.DAILY;
                }else if(frequency.contains("biweekly")){
                    yield ObservationFrequency.BIWEEKLY;
                }else if(frequency.contains("weekly")){
                    yield ObservationFrequency.WEEKLY;
                }else if(frequency.contains("monthly")){
                    yield ObservationFrequency.MONTHLY;
                }else if(frequency.contains("quarterly")){
                    yield ObservationFrequency.QUARTERLY;
                }else if(frequency.contains("semiannual") || frequency.contains("semi-annual")){
                    yield ObservationFrequency.SEMIANNUAL;
                }else if(frequency.contains("annual")){
                    yield ObservationFrequency.ANNUAL;
                }else{
                    yield ObservationFrequency.OTHER;
                }
            }
        };
    }

    private List<ExternalDataIndicatorResponse> parseResponse(
            String response,
            String indicatorCode,
            String countryCode,
            JsonNode metadata
    ) throws Exception {
        if (response == null || response.isBlank()) {
            return List.of();
        }

        JsonNode root = objectMapper.readTree(response);

        String indicatorName = metadata.path("title").asString(indicatorCode);
        String unit = metadata.path("units").asString(null);
        String frequencyText =  metadata.path("frequency").asString("");
        String frequencyShort = metadata.path("frequency_short").asString("");

        ObservationFrequency frequency = mapFrequency(frequencyShort, frequencyText);

        JsonNode observations = root.get("observations");


        if (observations == null || !observations.isArray()) {
            return List.of();
        }

        List<ExternalDataIndicatorResponse> responses = new ArrayList<>();

        for (JsonNode observation : observations) {
            String dateText =
                    observation.path("date").asString();

            String valueText =
                    observation.path("value").asString();

            if (dateText.isBlank()
                    || valueText.isBlank()
                    || ".".equals(valueText)) {
                continue;
            }

            responses.add(
                    new ExternalDataIndicatorResponse(
                            provider(),
                            indicatorCode,
                            indicatorName,
                            countryCode,
                            LocalDate.parse(dateText),
                            Double.parseDouble(valueText),
                            unit,
                            "FRED",
                            frequency
                    )
            );
        }

        return responses;
    }

    private JsonNode fetchSeriesMetadata(String indicatorCode){

        String response = restClient
                .get()
                .uri(uriBuilder -> uriBuilder
                        .scheme("https")
                        .host("api.stlouisfed.org")
                        .path("/fred/series")
                        .queryParam("series_id", indicatorCode)
                        .queryParam("api_key", apiKey)
                        .queryParam("file_type", "json")
                        .build()
                )
                .retrieve()
                .body(String.class);

        try{
            JsonNode root = objectMapper.readTree(response);

            JsonNode seriesArray = root.path("seriess");

            if (seriesArray == null || !seriesArray.isArray()) {
                throw new ExternalDataException(
                        "Invalid FRED metadata response for series " + indicatorCode
                );
            }

            if(seriesArray.size() < 1){
                throw new ExternalDataException(
                        "No FRED metadata found for series " + indicatorCode
                );
            }

            JsonNode metadata = seriesArray.get(0);

            System.out.println("EXTRACTED METADATA: " + metadata);

            return metadata;

        } catch (Exception e) {
            throw new ExternalDataException(
                    "Failed to parse FRED metadata for " + indicatorCode, e
            );
        }
    }
}
/*
Country	    Indicator	                        FRED series ID	    Frequency
Sri Lanka   Inflation (CPI percentage change)	FPCPITOTLZGLKA	    Annual
US	        Consumer Price Index	            CPIAUCSL	        Monthly
US	        Federal Funds Effective Rate	    FEDFUNDS	        Monthly

Sri Lanka (LKA)
- World Bank GDP growth
- World Bank inflation
- World Bank unemployment
- FRED Sri Lanka inflation

United States (USA)
- FRED CPI
- FRED Federal Funds Rate

Sri Lankan inflation
GET http://localhost:8082/api/external-data/indicators?provider=FRED&indicatorCode=FPCPITOTLZGLKA&countryCode=LKA&startDate=2020-01-01&endDate=2025-12-31

US interest rate
GET http://localhost:8082/api/external-data/indicators?provider=FRED&indicatorCode=FEDFUNDS&countryCode=USA&startDate=2020-01-01&endDate=2025-12-31

US Federal Funds Effective Rate
GET http://localhost:8082/api/external-data/indicators?provider=FRED&indicatorCode=FEDFUNDS&countryCode=USA&startDate=2020-01-01&endDate=2025-12-31

 */