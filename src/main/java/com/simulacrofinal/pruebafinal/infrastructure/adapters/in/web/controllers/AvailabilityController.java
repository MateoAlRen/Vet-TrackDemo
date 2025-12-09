package com.simulacrofinal.pruebafinal.infrastructure.adapters.in.web.controllers;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/availability")
public class AvailabilityController {

    @PostMapping
    public Map<String, Object> check(@RequestBody Map<String, String> req) {

        String key = req.get("veterinarianId") + req.get("date") + req.get("hour");

        int hash = key.hashCode();

        boolean disponible = hash % 2 == 0;

        return Map.of(
                "veterinarianId", req.get("veterinarianId"),
                "available", disponible,
                "motive", disponible ? "Schedule free" : "Not available"
        );
    }
}

