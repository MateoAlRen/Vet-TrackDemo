package com.simulacrofinal.pruebafinal.domain.ports.out;

import com.simulacrofinal.pruebafinal.domain.model.Appointment;

public interface AppointmentRepositoryPort {
    Appointment saveAppointment(Appointment appointment);
    Appointment findById(int id);
}
