package com.simulacrofinal.pruebafinal.application.usecases;

import com.simulacrofinal.pruebafinal.domain.model.Appointment;
import com.simulacrofinal.pruebafinal.domain.model.Diagnosis;
import com.simulacrofinal.pruebafinal.domain.ports.in.RegisterDiagnosisUseCase;
import com.simulacrofinal.pruebafinal.domain.ports.out.AppointmentRepositoryPort;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class RegisterDiagnosisServices implements RegisterDiagnosisUseCase {

    private final AppointmentRepositoryPort appointmentRepositoryPort;

    @Override
    public void registerDiagnosis(int appointmentId, Diagnosis d) {
        Appointment appointment = appointmentRepositoryPort.findById(appointmentId);
        appointment.assignDiagnosis(d);
        appointmentRepositoryPort.saveAppointment(appointment);
    }
}
