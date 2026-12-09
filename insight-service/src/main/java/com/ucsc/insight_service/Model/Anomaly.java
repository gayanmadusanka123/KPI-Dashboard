package com.ucsc.insight_service.Model;

import com.ucsc.insight_service.Dto.Enum.AnomalySeverity;
import com.ucsc.insight_service.Dto.Enum.AnomalyStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "anomalies")
public class Anomaly {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private UUID kpiId;

    private UUID actualId;

    private LocalDate periodStart;
    private LocalDate periodEnd;

    private BigDecimal actualValue;
    private BigDecimal expectedValue;
    private BigDecimal lowerBound;
    private BigDecimal upperBound;
    private Double zScore;

    @Enumerated(EnumType.STRING)
    private AnomalySeverity anomalySeverity;

    @Enumerated(EnumType.STRING)
    private AnomalyStatus anomalyStatus = AnomalyStatus.Open;

    @Column(columnDefinition = "TEXT")
    private String explanation;

    private LocalDateTime detectedAt = LocalDateTime.now();


}
