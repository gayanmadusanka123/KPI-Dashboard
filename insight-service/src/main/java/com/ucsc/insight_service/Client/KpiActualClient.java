package com.ucsc.insight_service.Client;

import com.ucsc.insight_service.Dto.KpiActualDto;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.List;
import java.util.UUID;

@Component
public class KpiActualClient {

    private final RestClient restClient;

    private String historyUrl;

    public KpiActualClient(RestClient.Builder restClientBuilder,
                           @Value("${kpi.service.actual.history}") String historyUrl) {
        this.restClient = restClientBuilder.baseUrl(historyUrl).build();
    }

    public List<KpiActualDto> getActualHistory(UUID kpiId) {

        return restClient.get()
                .uri("/observations/{kpiId}")
                .retrieve()
                .body(new ParameterizedTypeReference<>() {
                });
    }
}
