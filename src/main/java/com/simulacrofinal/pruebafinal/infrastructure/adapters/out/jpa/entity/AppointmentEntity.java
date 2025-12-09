package com.simulacrofinal.pruebafinal.infrastructure.adapters.out.jpa.entity;

import com.simulacrofinal.pruebafinal.domain.model.Diagnosis;
import com.simulacrofinal.pruebafinal.domain.model.Pet;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "appointment")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AppointmentEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int appointmentId;

    @ManyToOne(fetch = FetchType.LAZY)
    private PetEntity pet;

    private int veterinarianId;
    private LocalDate appointmentDate;
    private LocalTime appointmentHour;
    private String appointmentMotive;
    private String appointmentStatus;

    @OneToOne(cascade = CascadeType.ALL)
    private DiagnosisEntity diagnosisEntity;
}
