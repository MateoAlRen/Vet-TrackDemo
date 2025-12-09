package com.simulacrofinal.pruebafinal.domain.model;

import java.time.LocalDate;
import java.time.LocalTime;

public class Appointment {
    private int appointmentId;
    private Pet appointmentPet;
    private int veterinarianId;
    private LocalDate appointmentDate;
    private LocalTime appointmentHour;
    private String appointmentMotive;
    private String appointmentStatus;
    private Diagnosis appointmentDiagnosis;

    public Appointment(){}

    public Appointment(int appointmentId, Pet appointmentPet, int veterinarianId, LocalDate appointmentDate, LocalTime appointmentHour, String appointmentMotive, String appointmentStatus) {
        this.appointmentId = appointmentId;
        this.appointmentPet = appointmentPet;
        this.veterinarianId = veterinarianId;
        this.appointmentDate = appointmentDate;
        this.appointmentHour = appointmentHour;
        this.appointmentMotive = appointmentMotive;
        this.appointmentStatus = appointmentStatus;
    }

    public void confirm() { this.appointmentStatus = "CONFIRM"; }
    public void rejected() { this.appointmentStatus = "CANCELED"; }
    public void assignDiagnosis(Diagnosis d) { this.appointmentDiagnosis = d; }

    public int getAppointmentId() {
        return appointmentId;
    }

    public void setAppointmentId(int appointmentId) {
        this.appointmentId = appointmentId;
    }

    public Pet getAppointmentPet() {
        return appointmentPet;
    }

    public void setAppointmentPet(Pet appointmentPet) {
        this.appointmentPet = appointmentPet;
    }

    public int getVeterinarianId() {
        return veterinarianId;
    }

    public void setVeterinarianId(int veterinarianId) {
        this.veterinarianId = veterinarianId;
    }

    public LocalDate getAppointmentDate() {
        return appointmentDate;
    }

    public void setAppointmentDate(LocalDate appointmentDate) {
        this.appointmentDate = appointmentDate;
    }

    public LocalTime getAppointmentHour() {
        return appointmentHour;
    }

    public void setAppointmentHour(LocalTime appointmentHour) {
        this.appointmentHour = appointmentHour;
    }

    public String getAppointmentMotive() {
        return appointmentMotive;
    }

    public void setAppointmentMotive(String appointmentMotive) {
        this.appointmentMotive = appointmentMotive;
    }

    public String getAppointmentStatus() {
        return appointmentStatus;
    }

    public void setAppointmentStatus(String appointmentStatus) {
        this.appointmentStatus = appointmentStatus;
    }

    public Diagnosis getAppointmentDiagnosis() {
        return appointmentDiagnosis;
    }

    public void setAppointmentDiagnosis(Diagnosis appointmentDiagnosis) {
        this.appointmentDiagnosis = appointmentDiagnosis;
    }
}
