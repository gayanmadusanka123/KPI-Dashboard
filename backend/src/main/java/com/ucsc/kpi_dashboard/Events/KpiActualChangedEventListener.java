package com.ucsc.kpi_dashboard.Events;

import com.ucsc.kpi_dashboard.Service.ForecastCalculationClient;
import com.ucsc.kpi_dashboard.Service.PerformanceCalculationClient;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

@Component
@RequiredArgsConstructor
@Slf4j
public class KpiActualChangedEventListener {

    private final PerformanceCalculationClient performanceCalculationClient;
    private final ForecastCalculationClient forecastCalculationClient;

    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void handleKpiActualChangedEvent(KpiActualChangedEvent event) {

        try{
            log.info(
                    "Triggering performance calculation for KPI: {}",
                    event.kpiId()
            );

            performanceCalculationClient.triggerCalculation(event.kpiId());

        } catch (Exception e) {
            log.error(
                    "Performance calculation trigger failed for KPI: {}",
                    event.kpiId(),
                    e
            );
        }

        try {
            log.info(
                    "Triggering forecast calculation for KPI: {}",
                    event.kpiId()
            );

            forecastCalculationClient.triggerForecast(event.kpiId());

        }catch (Exception e) {
            log.error(
                    "Forecast calculation trigger failed for KPI: {}",
                    event.kpiId(),
                    e
            );
        }
    }
}
