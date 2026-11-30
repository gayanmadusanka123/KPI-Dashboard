package com.ucsc.kpi_dashboard.Service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.util.UUID;

@Component
public class ForecastCalculationClient {

    private final String mlServiceUrl;
    private final HttpClient httpClient;

    public ForecastCalculationClient(
            @Value("${ml.service.base-url}") String mlServiceUrl
    ){
        this.mlServiceUrl = mlServiceUrl;
        this.httpClient = HttpClient.newHttpClient();
    }

    public void triggerForecast(UUID kpiId){

        String requestBody = "{\"kpiId\":\"" + kpiId + "\",\"periods\":3}";

        System.out.println("Sending forecast request: " + requestBody);

        byte[] requestBytes = requestBody.getBytes(StandardCharsets.UTF_8);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(
                        mlServiceUrl + "/api/forecast/calculate"
                ))
                .version(HttpClient.Version.HTTP_1_1)
                .header("Content-Type", "application/json")
                .header("Accept", "application/json")
                .POST(HttpRequest.BodyPublishers.ofByteArray(requestBytes))
                .build();

        try {
            HttpResponse<String> response = httpClient.send(
                    request,
                    HttpResponse.BodyHandlers.ofString()
            );

            System.out.println("Forecast service status: " + response.statusCode());
            System.out.println("Forecast service body: " + response.body());

            if (response.statusCode() != 200){
                throw new IllegalStateException("Forecast calculation request failed: "
                        + response.body());
            }
        } catch (IOException e){
            throw new RuntimeException(
                    "Could not communicate with ML forecasting service", e
            );
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();

            throw new RuntimeException(
                    "ML forecasting request was interrupted", e
            );
        }
    }
}
