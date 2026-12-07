package com.ucsc.external_data_service.scenario.repository;

import com.ucsc.external_data_service.scenario.entity.ScenarioPreset;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ScenarioPresetRepository
        extends JpaRepository<ScenarioPreset, Long> {

    Optional<ScenarioPreset> findByCode(String name);

    List<ScenarioPreset> findByEnabledTrueOrderByIdAsc();

    Optional<ScenarioPreset> findByCodeAndEnabledTrue(String code);

    boolean existsByCode(String code);

}
