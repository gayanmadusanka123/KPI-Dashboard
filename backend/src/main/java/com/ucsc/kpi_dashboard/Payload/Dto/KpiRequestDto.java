package com.ucsc.kpi_dashboard.Payload.Dto;

import com.ucsc.kpi_dashboard.Domain.ActiveStatus;
import com.ucsc.kpi_dashboard.Domain.DepartmentType;
import com.ucsc.kpi_dashboard.Domain.KpiCategory;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.UUID;

@Data
public class KpiRequestDto {

    @NotBlank
    private String name;

    private String description;

    private KpiCategory category;

    private DepartmentType department;

    private UUID ownerId;

    private String dataSource;

    private String measurementUnit;

    private String reportingFrequency;

    private String directionOfGood;

    @NotNull
    private ActiveStatus status;

    private String notes;
}