package com.simulacrofinal.pruebafinal.infrastructure.adapters.in.web.dto;

import lombok.Data;

@Data
public class AppointmentRequest {
    private int petId;
    private int veterinarianId;
    private String date;
    private String hour;
    private String motive;
}
