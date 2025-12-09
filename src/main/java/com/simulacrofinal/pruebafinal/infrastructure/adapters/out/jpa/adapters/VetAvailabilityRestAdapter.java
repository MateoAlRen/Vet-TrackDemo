package com.simulacrofinal.pruebafinal.infrastructure.adapters.out.jpa.adapters;

import com.simulacrofinal.pruebafinal.domain.ports.out.VetAvailabilityPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Component
@RequiredArgsConstructor
public class VetAvailabilityRestAdapter implements VetAvailabilityPort {

    private final RestTemplate restTemplate;

    @Override
    public boolean itsAvailable(int vetId, String date, String hour) {
        Map<String, Object> body = Map.of(
                "veterinarianId", vetId,
                "date", date,
                "hour", hour
        );

        Map resp = restTemplate.postForObject(
                "http://vet-availability-mock-service/availability",
                body,
                Map.class
        );

        return (boolean) resp.get("available");
    }
}
