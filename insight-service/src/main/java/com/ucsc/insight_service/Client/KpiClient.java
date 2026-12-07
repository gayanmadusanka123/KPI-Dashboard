package com.ucsc.insight_service.Client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.List;
import java.util.UUID;

@Component
public class KpiClient {

    private final RestClient restClient;

    private String historyUrl;

    public KpiClient(RestClient.Builder restClientBuilder,
                               @Value("${kpi.service.kpi}") String historyUrl) {
        this.restClient = restClientBuilder.baseUrl(historyUrl).build();
    }

    public List<ActualHistoryClient> getActualHistory(UUID kpiId) {

        return restClient.get()
                .uri("/observations/{kpiId}")
                .retrieve()
                .body(new ParameterizedTypeReference<>() {
                });
    }
}
