package com.ucsc.external_data_service.scenario.service;

import com.ucsc.external_data_service.scenario.entity.ScenarioIndicatorAdjustment;
import com.ucsc.external_data_service.scenario.entity.ScenarioPreset;
import com.ucsc.external_data_service.scenario.repository.ScenarioIndicatorAdjustmentRepository;
import com.ucsc.external_data_service.scenario.repository.ScenarioPresetRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;

@Component
@RequiredArgsConstructor
public class ScenarioPresetSeeder implements CommandLineRunner {

    private final ScenarioPresetRepository presetRepository;
    private final ScenarioIndicatorAdjustmentRepository adjustmentRepository;

    @Override
    @Transactional
    public void run(String... args) throws Exception {
        createPreset(
                "FAVOURABLE",
                "Favourable",
                "Positive economic conditions",
                Map.of(
                        "GDP_GROWTH", 0.10,
                        "INFLATION", -0.10,
                        "UNEMPLOYMENT", -0.10,
                        "INTEREST_RATE", -0.10
                )
        );

        createPreset(
                "STABLE",
                "Stable",
                "Economic conditions remain near baseline",
                Map.of(
                        "GDP_GROWTH", 0.0,
                        "INFLATION", 0.0,
                        "UNEMPLOYMENT", 0.0,
                        "INTEREST_RATE", 0.0
                )
        );

        createPreset(
                "ADVERSE",
                "Adverse",
                "Challenging economic conditions",
                Map.of(
                        "GDP_GROWTH", -0.10,
                        "INFLATION", 0.10,
                        "UNEMPLOYMENT", 0.10,
                        "INTEREST_RATE", 0.10
                )
        );
    }

    private void createPreset(
            String code,
            String name,
            String description,
            Map<String, Double> assumptions){

        ScenarioPreset preset = presetRepository.findByCode(code)
                .orElseGet(() -> {
                    ScenarioPreset newPreset = new ScenarioPreset();
                    newPreset.setCode(code);
                    newPreset.setName(name);
                    newPreset.setDescription(description);
                    newPreset.setEnabled(true);
                    newPreset.setSystemDefined(true);

                    return presetRepository.save(newPreset);
                });

        if(adjustmentRepository
                .findByScenarioPreset_Id(preset.getId()).isEmpty()){

            assumptions.forEach((indicatorCode, value) -> {
                ScenarioIndicatorAdjustment adjustment = new ScenarioIndicatorAdjustment();
                adjustment.setScenarioPreset(preset);
                adjustment.setIndicatorCode(indicatorCode);
                adjustment.setAdjustmentType(
                        ScenarioIndicatorAdjustment.AdjustmentType.PERCENT_CHANGE
                );
                adjustment.setAdjustmentValue(value);
                adjustment.setUnit("relative_fraction");

                adjustmentRepository.save(adjustment);
            });
        }
    }
}
