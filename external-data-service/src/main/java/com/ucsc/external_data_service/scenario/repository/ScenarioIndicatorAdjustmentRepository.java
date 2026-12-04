package com.ucsc.external_data_service.scenario.repository;

import com.ucsc.external_data_service.scenario.entity.ScenarioIndicatorAdjustment;
import com.ucsc.external_data_service.scenario.entity.ScenarioPreset;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ScenarioIndicatorAdjustmentRepository
        extends JpaRepository<ScenarioIndicatorAdjustment, Long> {

    List<ScenarioIndicatorAdjustment> findByScenarioPreset_Id(Long presetId);

    void deleteByScenarioPreset_Id(Long presetId);

}
