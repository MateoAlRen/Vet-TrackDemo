package com.simulacrofinal.pruebafinal.application.usecases;

import com.simulacrofinal.pruebafinal.domain.model.Appointment;
import com.simulacrofinal.pruebafinal.domain.model.Pet;
import com.simulacrofinal.pruebafinal.domain.ports.in.CreateAppointmentUseCase;
import com.simulacrofinal.pruebafinal.domain.ports.out.AppointmentRepositoryPort;
import com.simulacrofinal.pruebafinal.domain.ports.out.PetRepositoryPort;
import com.simulacrofinal.pruebafinal.domain.ports.out.VetAvailabilityPort;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;

@AllArgsConstructor
@Service
public class CreateAppointmentService implements CreateAppointmentUseCase {

    private final PetRepositoryPort petRepositoryPort;
    private final AppointmentRepositoryPort appointmentRepositoryPort;
    private final VetAvailabilityPort vetAvailabilityPort;

    @Override
    public int createAppointment(int petId, int veterinarianId, String date, String hour, String motive) {

        Pet pet = petRepositoryPort.findById(petId);

        if(!pet.isPetStatus() == false){
            return 0;
        }

        boolean available = vetAvailabilityPort.itsAvailable(veterinarianId,date,hour);

        Appointment appointment = new Appointment(
                1,
                pet,
                veterinarianId,
                LocalDate.parse(date),
                LocalTime.parse(hour),
                motive,
                "IN PROGRESS"

        );

        appointmentRepositoryPort.saveAppointment(appointment);

        return appointment.getAppointmentId();
    }
}
