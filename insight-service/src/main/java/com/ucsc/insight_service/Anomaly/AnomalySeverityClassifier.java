package com.ucsc.insight_service.Anomaly;

import com.ucsc.insight_service.Dto.Enum.AnomalySeverity;
import org.springframework.stereotype.Component;

@Component
public class AnomalySeverityClassifier {

    public AnomalySeverity classify(
            double zScore,
            boolean iqrAnomaly,
            boolean forecastDeviation

    ){
        double absoluteZScore = Math.abs(zScore);

        if(absoluteZScore >= 4 || (absoluteZScore >= 3 && iqrAnomaly && forecastDeviation)) {
            return AnomalySeverity.High;
        }

        if(absoluteZScore >= 3 ||(iqrAnomaly && forecastDeviation) ) {
            return  AnomalySeverity.Medium;
        }

        return AnomalySeverity.Low;
    }
}
