package com.simulacrofinal.pruebafinal.domain.ports.out;

import com.simulacrofinal.pruebafinal.domain.model.Pet;

public interface PetRepositoryPort {
    Pet savePet(Pet pet);
    Pet findById(int id);
}
