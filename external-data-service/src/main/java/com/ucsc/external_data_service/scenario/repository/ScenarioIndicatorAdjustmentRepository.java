package com.ucsc.external_data_service.scenario.repository;

import com.ucsc.external_data_service.scenario.entity.ScenarioIndicatorAdjustment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ScenarioIndicatorAdjustmentRepository
        extends JpaRepository<ScenarioIndicatorAdjustment, Long> {

    List<ScenarioIndicatorAdjustment> findByScenarioPreset_Id(Long presetId);

    void deleteByScenarioPreset_Id(Long presetId);
}
