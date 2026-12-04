package com.ucsc.external_data_service.Connector;

import com.ucsc.external_data_service.Dto.ExternalDataIndicatorResponse;
import com.ucsc.external_data_service.Entity.ObservationFrequency;
import com.ucsc.external_data_service.Exception.ExternalDataException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Component
@RequiredArgsConstructor
public class WorldBankConnector implements ExternalDataConnector{

    private final RestClient restClient;
    private final ObjectMapper objectMapper;


    @Override
    public String provider() {
        return "WORLD_BANK";
    }

    @Override
    public List<ExternalDataIndicatorResponse> getData(String indicatorCode, String countryCode, LocalDate startDate, LocalDate endDate) {
        try{
           String response = restClient
                   .get()
                   .uri(uriBuilder -> uriBuilder
                           .scheme("https")
                           .host("api.worldbank.org")
                           .path(
                                   "/v2/country/{countryCode}/" +
                                           "indicator/{indicator}"
                           )
                           .queryParam(
                                   "date",
                                   startDate.getYear() + ":" +
                                           endDate.getYear()

                           )
                                   .queryParam("format","json")
                                   .queryParam("per_page",1000)
                                   .build(countryCode, indicatorCode)
                           ).retrieve()
                   .body(String.class);

           return parseResponse(
                   response,
                   indicatorCode,
                   countryCode,
                   startDate,
                   endDate
           );
        }catch (Exception e){
            throw new ExternalDataException(
                    "World Bank request failes for indicator" +
                            indicatorCode + " and country " + countryCode,e
            );
        }
    }

    private List<ExternalDataIndicatorResponse> parseResponse(String response, String indicatorCode, String countryCode, LocalDate startDate, LocalDate endDate) throws  Exception {
        if(response == null || response.isBlank()){
            return List.of();
        }

        JsonNode root = objectMapper.readTree(response);

        if(!root.isArray() ||  root.size() < 2){
            return List.of();
        }

        JsonNode observations = root.get(1);

        if(!observations.isArray()){
            return List.of();
        }

        List<ExternalDataIndicatorResponse> responses = new ArrayList<>();

        for(JsonNode observation : observations){
            JsonNode valueNode = observation.get("value");

            JsonNode dateNode = observation.get("date");

            if(valueNode == null || dateNode == null || valueNode.isNull() || dateNode.isNull()){
                continue;
            }

            LocalDate observationDate = LocalDate.of(Integer.parseInt(dateNode.asText()),1,1);

            if(observationDate.isBefore(startDate) || observationDate.isAfter(endDate)){
                continue;
            }

            responses.add(
                    new ExternalDataIndicatorResponse(
                            provider(),
                            indicatorCode,
                            indicatorCode,
                            countryCode,
                            observationDate,
                            valueNode.asDouble(),
                            "percentage",
                            "World Bank",
                            ObservationFrequency.ANNUAL
                            )
            );
        }

        return responses;
    }
}


//endpoint
//GDP Growth   -> GET http://localhost:8082/api/external-data/indicators?provider=WORLD_BANK&indicatorCode=NY.GDP.MKTP.KD.ZG&countryCode=LKA&startDate=2020-01-01&endDate=2025-12-31
//Inflation    -> GET http://localhost:8082/api/external-data/indicators?provider=WORLD_BANK&indicatorCode=FP.CPI.TOTL.ZG&countryCode=LKA&startDate=2020-01-01&endDate=2025-12-31
//Unemployment -> GET http://localhost:8082/api/external-data/indicators?provider=WORLD_BANK&indicatorCode=SL.UEM.TOTL.ZS&countryCode=LKA&startDate=2020-01-01&endDate=2025-12-31
//DELETE http://localhost:8082/api/external-data/cache