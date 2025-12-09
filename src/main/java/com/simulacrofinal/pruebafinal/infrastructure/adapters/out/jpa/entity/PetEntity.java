package com.simulacrofinal.pruebafinal.infrastructure.adapters.out.jpa.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "mascotas")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PetEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int petId;

    @Column(nullable = false, name = "petName")
    private String petName;
    @Column(nullable = false, name = "petSpecie")
    private String petSpecie;
    @Column(nullable = false, name = "petRace")
    private String petRace;
    @Column(nullable = false, name = "petAge")
    private int petAge;
    @Column(nullable = false, name = "petOwner")
    private String petOwner;
    @Column(nullable = false, name = "ownerDocument")
    private String ownerDocument;
    @Column(nullable = false, name = "petStatus")
    private boolean petStatus;
}
