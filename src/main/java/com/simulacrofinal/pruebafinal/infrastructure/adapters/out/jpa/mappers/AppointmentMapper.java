package com.simulacrofinal.pruebafinal.infrastructure.adapters.out.jpa.mappers;

import com.simulacrofinal.pruebafinal.domain.model.Appointment;
import com.simulacrofinal.pruebafinal.infrastructure.adapters.out.jpa.entity.AppointmentEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AppointmentMapper {
    AppointmentEntity toEntity(Appointment a);
    Appointment toDomain(AppointmentEntity e);
}
