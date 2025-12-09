package com.simulacrofinal.pruebafinal.infrastructure.adapters.out.jpa;

import com.simulacrofinal.pruebafinal.infrastructure.adapters.out.jpa.entity.PetEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PetJpaRepository extends JpaRepository<PetEntity, Integer> {}
