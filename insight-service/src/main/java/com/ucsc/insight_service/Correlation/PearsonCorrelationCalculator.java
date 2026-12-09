//measures the strength and direction of a straight-line (linear) relationship between two continuous variables on a scale from -1 to +1

package com.ucsc.insight_service.Correlation;

import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class PearsonCorrelationCalculator {

    public double calculatePearsonCorrelation(
            List<Double> x, List<Double> y
    ){
        if(x.size() != y.size() || x.size() < 3){
            throw new IllegalArgumentException("Invalid data provided");
        }

        double meanX  = x.stream().mapToDouble(Double::doubleValue).average().orElse(0);

        double meanY  = y.stream().mapToDouble(Double::doubleValue).average().orElse(0);

        double numerator = 0;
        double sumX = 0;
        double sumY = 0;

        for (int i =0; i < x.size(); i++){
            double dx = x.get(i) - meanX;
            double dy = y.get(i) - meanY;

            numerator += dx * dy;
            sumX += dx * dx;
            sumY += dy * dy;

        }

        double denominator = Math.sqrt(sumX * sumY);

        if(denominator == 0){
            return Double.NaN;
        }

        return numerator / denominator;
    }
}
