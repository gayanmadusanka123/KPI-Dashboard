package com.ucsc.insight_service.Repository;


import com.ucsc.insight_service.Dto.Enum.AnomalyStatus;
import com.ucsc.insight_service.Model.Anomaly;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface AnomalyRepository extends JpaRepository<Anomaly,Long> {

    List<Anomaly> findByKpiIdOrderByDetectedAtDesc(UUID kpiId);

    List<Anomaly> findByStatusOrderByDetectedAtDesc(AnomalyStatus status);

    boolean existsByActualId(UUID actualId);
}
