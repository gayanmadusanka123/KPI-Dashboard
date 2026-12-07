package com.ucsc.insight_service.Anomaly;

import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class IQRDetector {

    public boolean isAnomaly(
            List<Double> historicalValues,
            double actualValues
    ) {
        if (historicalValues.size() < 4) {
            return false;
        }

        List<Double> sorted = historicalValues.stream().sorted().toList();

        double q1 = calculatePercentile(sorted, 25);
        double q3 = calculatePercentile(sorted, 75);


        double iqr = q3 - q1;

        double lowerBound = q1 - (1.5 * iqr);
        double upperBound = q3 + (1.5 * iqr);

        return actualValues < lowerBound || actualValues > upperBound;

    }


    private double calculatePercentile(List<Double> values, double percentile) {
        double position = percentile / 100.0 * (values.size() - 1);

        int lowerIndex = (int) Math.floor(position);
        int upperIndex = (int) Math.ceil(position);

        if (lowerIndex == upperIndex) {
            return values.get(lowerIndex);
        }

        double weight = position - lowerIndex;

        return values.get(lowerIndex) + weight * (values.get(upperIndex) - values.get(lowerIndex));

    }
}
