package com.simulacrofinal.pruebafinal.domain.model;


public class Pet {
    private Long petId;
    private String petName;
    private String petSpecie;
    private String petRace;
    private int petAge;
    private String petOwner;
    private String ownerDocument;
    private boolean petStatus;

    public Pet(){}

    public Pet(Long petId, String petName, String petSpecie, String petRace, int petAge, String petOwner, String ownerDocument, boolean petStatus) {
        this.petId = petId;
        this.petName = petName;
        this.petSpecie = petSpecie;
        this.petRace = petRace;
        this.petAge = petAge;
        this.petOwner = petOwner;
        this.ownerDocument = ownerDocument;
        this.petStatus = petStatus;
    }

    public Long getPetId() {
        return petId;
    }

    public void setPetId(Long petId) {
        this.petId = petId;
    }

    public String getPetName() {
        return petName;
    }

    public void setPetName(String petName) {
        this.petName = petName;
    }

    public String getPetSpecie() {
        return petSpecie;
    }

    public void setPetSpecie(String petSpecie) {
        this.petSpecie = petSpecie;
    }

    public String getPetRace() {
        return petRace;
    }

    public void setPetRace(String petRace) {
        this.petRace = petRace;
    }

    public int getPetAge() {
        return petAge;
    }

    public void setPetAge(int petAge) {
        this.petAge = petAge;
    }

    public String getPetOwner() {
        return petOwner;
    }

    public void setPetOwner(String petOwner) {
        this.petOwner = petOwner;
    }

    public String getOwnerDocument() {
        return ownerDocument;
    }

    public void setOwnerDocument(String ownerDocument) {
        this.ownerDocument = ownerDocument;
    }

    public boolean isPetStatus() {
        return petStatus;
    }

    public void setPetStatus(boolean petStatus) {
        this.petStatus = petStatus;
    }
}
