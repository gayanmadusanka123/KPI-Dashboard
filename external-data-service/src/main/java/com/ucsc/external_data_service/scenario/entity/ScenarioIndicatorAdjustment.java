package com.ucsc.external_data_service.scenario.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(
        name = "scenario_indicator_adjustments",
        uniqueConstraints = {
                @UniqueConstraint(
                        columnNames = {"scenario_preset_id\", \"indicator_code"}
                )
        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ScenarioIndicatorAdjustment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "scenario_preset_id", nullable = false)
    private ScenarioPreset scenarioPreset;

    @Column(name = "indicator_code", nullable = false)
    private String indicatorCode;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AdjustmentType adjustmentType;

    @Column(nullable = false)
    private Double adjustmentValue;

    @Column(length = 50)
    private String unit;

    public enum AdjustmentType{
        ABSOLUTE_DELTA,
        PERCENT_CHANGE
    }
}
