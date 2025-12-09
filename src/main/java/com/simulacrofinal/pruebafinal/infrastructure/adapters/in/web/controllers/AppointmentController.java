package com.simulacrofinal.pruebafinal.infrastructure.adapters.in.web.controllers;

import com.simulacrofinal.pruebafinal.domain.model.Diagnosis;
import com.simulacrofinal.pruebafinal.domain.ports.in.ConfirmAppointmentUseCase;
import com.simulacrofinal.pruebafinal.domain.ports.in.CreateAppointmentUseCase;
import com.simulacrofinal.pruebafinal.domain.ports.in.RegisterDiagnosisUseCase;
import com.simulacrofinal.pruebafinal.infrastructure.adapters.in.web.dto.AppointmentRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/appointments")
@RequiredArgsConstructor
public class AppointmentController {

    private final CreateAppointmentUseCase create;
    private final ConfirmAppointmentUseCase confirm;
    private final RegisterDiagnosisUseCase diagnosis;

    @PostMapping("/request")
    public int request(@RequestBody AppointmentRequest req) {
        return create.createAppointment(
                req.getPetId(),
                req.getVeterinarianId(),
                req.getDate(),
                req.getHour(),
                req.getMotive()
        );
    }

    @PostMapping("/{id}/confirm")
    public void confirm(@PathVariable int id) {
        confirm.confirmAppointment(id);
    }

    @PostMapping("/{id}/diagnosis")
    public void diagnosis(@PathVariable int id, @RequestBody Diagnosis d) {
        diagnosis.registerDiagnosis(id, d);
    }
}
