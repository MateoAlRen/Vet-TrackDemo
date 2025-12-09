package com.simulacrofinal.pruebafinal.domain.ports.in;

public interface CreateAppointmentUseCase {
    int createAppointment(int petId, int veterinarianId, String date, String hour, String motive);
}
