package com.simulacrofinal.pruebafinal.infrastructure.adapters.out.jpa;

import com.simulacrofinal.pruebafinal.infrastructure.adapters.out.jpa.entity.AppointmentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppointmentJpaRepository extends JpaRepository<AppointmentEntity, Integer> {}
