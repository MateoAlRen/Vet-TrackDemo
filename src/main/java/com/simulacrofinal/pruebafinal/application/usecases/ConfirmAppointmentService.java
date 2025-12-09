package com.simulacrofinal.pruebafinal.application.usecases;

import com.simulacrofinal.pruebafinal.domain.model.Appointment;
import com.simulacrofinal.pruebafinal.domain.ports.in.ConfirmAppointmentUseCase;
import com.simulacrofinal.pruebafinal.domain.ports.in.CreateAppointmentUseCase;
import com.simulacrofinal.pruebafinal.domain.ports.out.AppointmentRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class ConfirmAppointmentService implements ConfirmAppointmentUseCase {

    private final AppointmentRepositoryPort appointmentRepositoryPort;


    @Override
    public void confirmAppointment(int appointmentId) {
        Appointment a = appointmentRepositoryPort.findById(appointmentId);
        a.confirm();
        appointmentRepositoryPort.saveAppointment(a);
    }

}
