package com.simulacrofinal.pruebafinal.infrastructure.adapters.out.jpa.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "diagnosticos")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DiagnosisEntity{
    @Id
    @GeneratedValue
    private Long diagnosisId;
    private String diagnosisDescription;
    private String diagnosisTreatment;
}

