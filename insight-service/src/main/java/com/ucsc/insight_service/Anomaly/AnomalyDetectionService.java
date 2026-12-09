package com.ucsc.insight_service.Anomaly;

import com.ucsc.insight_service.Client.ForecastClient;
import com.ucsc.insight_service.Client.KpiActualClient;
import com.ucsc.insight_service.Client.KpiMetaDataClient;
import com.ucsc.insight_service.Dto.AnomalyResultDto;
import com.ucsc.insight_service.Dto.Enum.AnomalySeverity;
import com.ucsc.insight_service.Dto.KpiActualDto;
import com.ucsc.insight_service.Dto.KpiForeCastResponseDto;
import com.ucsc.insight_service.Model.Anomaly;
import com.ucsc.insight_service.Repository.AnomalyRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class AnomalyDetectionService {

    private final ZScoreDetector zScoreDetector;
    private final IQRDetector iQRDetector;
    private final ForecastDeviationDetector forecastDeviationDetector;
    private final AnomalySeverityClassifier anomalySeverityClassifier;

    private final AnomalyRepository anomalyRepository;

    private final KpiMetaDataClient kpiMetaDataClient;
    private final ForecastClient forecastClient;
    private final KpiActualClient kpiActualClient;

    List<AnomalyResultDto> detectAnomalies(UUID kpiId) {


        List<KpiActualDto> actuals = kpiActualClient.getActualHistory(kpiId);

        List<KpiForeCastResponseDto> forecastResponse = forecastClient.getForecastByKpiId(kpiId);

        List<AnomalyResultDto> anomalies = new ArrayList<>();

        List<Double> historicalValues = new ArrayList<>();

        for (KpiActualDto actual : actuals) {
            double value = actual.actualValue().doubleValue();

            if (historicalValues.size() >= 4) {
                double zScore = zScoreDetector.calculateZScore(historicalValues, value);

                boolean zAnomaly = zScoreDetector.isAnomaly(zScore);

                boolean iqrAnomaly = iQRDetector.isAnomaly(historicalValues, value);

                KpiForeCastResponseDto forecast = findMatchingForecast(
                        forecastResponse, actual
                );

                boolean forecastDeviation = forecast != null && forecastDeviationDetector.isAnomaly(
                        actual.actualValue(),
                        forecast.lowerBound(),
                        forecast.upperBound()
                );

                if (zAnomaly || iqrAnomaly || forecastDeviation) {
                    AnomalySeverity severity = anomalySeverityClassifier.classify(zScore, iqrAnomaly, forecastDeviation);

                    anomalies.add(new AnomalyResultDto(
                            actual.kpiId(),
                            actual.id(),
                            actual.periodStart(),
                            actual.periodEnd(),
                            actual.actualValue(),
                            forecast == null ? null : forecast.forecastValue(),
                            forecast == null ? null : forecast.lowerBound(),
                            forecast == null ? null : forecast.upperBound(),
                            zScore,
                            zAnomaly,
                            iqrAnomaly,
                            forecastDeviation,
                            severity,
                            null

                    ));
                }

            }
            log.info("Detected {} anomalies for id {}", anomalies.size(), kpiId);
            historicalValues.add(value);

        }

        return anomalies;
    }

    private KpiForeCastResponseDto findMatchingForecast(List<KpiForeCastResponseDto> forecastResponse, KpiActualDto actual) {

        return forecastResponse.stream()
                .filter(f ->
                        f.forecastDate().equals(actual.periodEnd()))
                .findFirst()
                .orElse(null);
    }

    public void saveAnomalies(List<AnomalyResultDto> anomalies) {
        for(AnomalyResultDto anomaly : anomalies) {
            boolean exists = anomalyRepository.existsByActualId(anomaly.actualId());

            if(exists) {
                continue;
            }

            Anomaly result = new Anomaly();

            result.setKpiId(anomaly.kpiId());
            result.setActualId(anomaly.actualId());
            result.setPeriodStart(anomaly.periodStart());
            result.setPeriodEnd(anomaly.periodEnd());
            result.setActualValue(anomaly.actualValue());
            result.setExpectedValue(anomaly.expectedValue());
            result.setLowerBound(anomaly.lowerBound());
            result.setUpperBound(anomaly.upperbound());
            result.setZScore(anomaly.zScore());
            result.setAnomalySeverity(anomaly.severity());

            log.info("Saving anomaly {} ", result);
            anomalyRepository.save(result);


        }
    }


}
