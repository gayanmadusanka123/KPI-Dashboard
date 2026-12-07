package com.ucsc.insight_service.Client;

import com.ucsc.insight_service.Dto.KpiForeCastResponseDto;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.List;
import java.util.UUID;


@Component
public class ForecastClient {

    private final RestClient restClient;

    public ForecastClient(RestClient.Builder restClientBuilder,
                          @Value("${forecast.service.baseUrl}") String baseUrl
    ) {

        this.restClient = restClientBuilder.baseUrl(baseUrl).build();


    }


    public List<KpiForeCastResponseDto> getForecastByKpiId(UUID kpiId) {

        return restClient.get()
                .uri("/{kpiId}", kpiId)
                .retrieve()
                .body(new ParameterizedTypeReference<>() {
                });
    }


}
