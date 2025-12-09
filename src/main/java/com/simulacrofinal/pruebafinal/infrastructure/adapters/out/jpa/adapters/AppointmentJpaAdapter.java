package com.simulacrofinal.pruebafinal.infrastructure.adapters.out.jpa.adapters;

import com.simulacrofinal.pruebafinal.domain.model.Appointment;
import com.simulacrofinal.pruebafinal.domain.ports.out.AppointmentRepositoryPort;
import com.simulacrofinal.pruebafinal.infrastructure.adapters.out.jpa.AppointmentJpaRepository;
import com.simulacrofinal.pruebafinal.infrastructure.adapters.out.jpa.entity.AppointmentEntity;
import com.simulacrofinal.pruebafinal.infrastructure.adapters.out.jpa.mappers.AppointmentMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AppointmentJpaAdapter implements AppointmentRepositoryPort {

    private final AppointmentJpaRepository appointmentJpaRepository;
    private final AppointmentMapper appointmentMapper;

    @Override
    public Appointment saveAppointment(Appointment appointment) {
        AppointmentEntity apt = appointmentMapper.toEntity(appointment);
        return appointmentMapper.toDomain(appointmentJpaRepository.save(apt));
    }

    @Override
    public Appointment findById(int id) {
        return appointmentMapper.toDomain(appointmentJpaRepository.findById(id).orElseThrow());
    }
}
