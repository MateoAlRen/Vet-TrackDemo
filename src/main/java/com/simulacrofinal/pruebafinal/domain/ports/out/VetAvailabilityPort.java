package com.simulacrofinal.pruebafinal.domain.ports.out;

public interface VetAvailabilityPort {
    boolean itsAvailable(int vetId, String date, String hour);
}
