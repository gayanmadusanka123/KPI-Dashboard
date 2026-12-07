package com.ucsc.insight_service.Anomaly;

import com.ucsc.insight_service.Dto.Enum.AnomalySeverity;
import org.springframework.stereotype.Component;

@Component
public class AnomalySeverityClassifier {

    public AnomalySeverity Classify(
            double zScore,
            boolean iqrAnomaly,
            boolean forecastDeviation

    ){
        double absoluteZScore = Math.abs(zScore);

        if(absoluteZScore)
    }
}
