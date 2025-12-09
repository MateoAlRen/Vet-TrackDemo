package com.simulacrofinal.pruebafinal.infrastructure.adapters.out.jpa.adapters;

import com.simulacrofinal.pruebafinal.domain.model.Pet;
import com.simulacrofinal.pruebafinal.domain.ports.out.PetRepositoryPort;
import com.simulacrofinal.pruebafinal.infrastructure.adapters.out.jpa.PetJpaRepository;
import com.simulacrofinal.pruebafinal.infrastructure.adapters.out.jpa.mappers.PetMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class PetJpaAdapter implements PetRepositoryPort {

    private final PetJpaRepository petJpaRepository;
    private final PetMapper petMapper;

    @Override
    public Pet savePet(Pet pet) {
        return petMapper.toDomain(petJpaRepository.save(petMapper.toEntity(pet)));
    }

    @Override
    public Optional<Pet> findById(int id) {
        return petMapper.toDomain(petJpaRepository.findById(id).orElseThrow());
    }
}
