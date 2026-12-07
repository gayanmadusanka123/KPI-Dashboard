package com.ucsc.insight_service.Anomaly;

import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class ForecastDeviationDetector {

    public boolean isAnomaly(
            BigDecimal actualValue,
            BigDecimal lowerBound,
            BigDecimal upperBound
    ){
        if(lowerBound == null || upperBound == null){
            return false;
        }

        return actualValue.compareTo(lowerBound) < 0 ||  actualValue.compareTo(upperBound) > 0;
    }
}
