package com.ucsc.insight_service.Anomaly;

import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ZScoreDetector {
    public double calculateZScore(
            List<Double> historicalValues,
            double actualValues
    ) {
        if (historicalValues.size() < 2) {
            return 0;
        }

        double mean = historicalValues.stream()
                .mapToDouble(Double::doubleValue)
                .average()
                .orElse(0);

        double variance = historicalValues.stream()
                .mapToDouble(value -> Math.pow(value - mean, 2))
                .sum() / (historicalValues.size() - 1);

        double standardDeviation = Math.sqrt(variance);

        if (standardDeviation == 0) {
            return actualValues == mean ? 0 : Double.POSITIVE_INFINITY;
        }

        return (actualValues - mean) / standardDeviation;
    }

    public boolean isAnomaly(double zScore) {
        return Math.abs(zScore) > 3.0;
    }
}
