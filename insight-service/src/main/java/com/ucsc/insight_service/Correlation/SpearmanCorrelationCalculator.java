package com.ucsc.insight_service.Correlation;

import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

@Component
public class SpearmanCorrelationCalculator {

    private final PearsonCorrelationCalculator pearsonCorrelationCalculator;

    public SpearmanCorrelationCalculator(
            PearsonCorrelationCalculator pearsonCorrelationCalculator
    ) {
        this.pearsonCorrelationCalculator = pearsonCorrelationCalculator;
    }

    public double calculateSpearmanCorrelation(List<Double> x, List<Double> y) {
        return pearsonCorrelationCalculator.calculatePearsonCorrelation(
                calculateRanks(x),
                calculateRanks(y)
        );
    }

    private List<Double> calculateRanks(List<Double> values) {
        List<Integer> indexes = new ArrayList<>();

        for (int i = 0; i < values.size(); i++) {
            indexes.add(i);
        }

        indexes.sort(Comparator.comparingDouble(values::get));

        Double[] ranks = new Double[indexes.size()];

        int i = 0;

        while (i < indexes.size()) {
            int j = 0;

            while (j + 1 < indexes.size() && values.get(indexes.get(j)).equals(values.get(indexes.get(j + 1)))) {
                j++;
            }

            double averageRank = (double) ((i + 1) + (j + 1)) / 2;

            for (int k = i; k <= j; k++) {
                ranks[indexes.get(k)] = averageRank;
            }

            i = j + 1;
        }

        return Arrays.asList(ranks);
    }
}
