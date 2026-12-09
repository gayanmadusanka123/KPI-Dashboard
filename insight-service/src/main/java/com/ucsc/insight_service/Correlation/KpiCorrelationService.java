package com.ucsc.insight_service.Correlation;

import com.ucsc.insight_service.Dto.CorrelationResultDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.math3.distribution.TDistribution;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@Slf4j
@RequiredArgsConstructor
public class KpiCorrelationService {

    private final PearsonCorrelationCalculator pearsonCorrelationCalculator;
    private final SpearmanCorrelationCalculator spearmanCorrelationCalculator;

    public CorrelationResultDto calculateCorrelation(
            UUID firstKpiId,
            UUID secondKpiId,
            List<Double> firstValue,
            List<Double> secondValue
    ) {
        double pearsonValue = pearsonCorrelationCalculator.calculatePearsonCorrelation(
                firstValue, secondValue
        );

        double spearmanValue = spearmanCorrelationCalculator.calculateSpearmanCorrelation(
                firstValue, secondValue
        );

        //Approximate p value for pearson corr
        double pValue = calculatePearsonPValue(
                pearsonValue, firstValue.size()
        );

        return new CorrelationResultDto(
                firstKpiId,
                secondKpiId,
                pearsonValue,
                spearmanValue,
                pValue,
                pValue < 0.05
        );
    }

    private double calculatePearsonPValue(double r, int size) {
//        r is for pearson correlation coefficient
        if (!Double.isFinite(r) || size < 3) {
            return 1.0;
        }

        if (Math.abs(r) >= 1.0) {
            return 0.0;
        }
// t is for significance signal
        double t = Math.abs(r) * Math.sqrt((size - 2.0) / (1.0 - r * r));

        TDistribution distribution = new TDistribution(size - 2);

        return 2.0 * (1.0 - distribution.cumulativeProbability(t));


    }
}
