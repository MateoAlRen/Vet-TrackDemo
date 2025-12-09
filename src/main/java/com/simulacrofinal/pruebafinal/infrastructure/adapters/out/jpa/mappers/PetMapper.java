package com.simulacrofinal.pruebafinal.infrastructure.adapters.out.jpa.mappers;

import com.simulacrofinal.pruebafinal.domain.model.Pet;
import com.simulacrofinal.pruebafinal.infrastructure.adapters.out.jpa.entity.PetEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PetMapper {
    PetEntity toEntity(Pet p);
    Pet toDomain(PetEntity e);
}
