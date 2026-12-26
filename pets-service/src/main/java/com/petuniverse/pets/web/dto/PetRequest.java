package com.petuniverse.pets.web.dto;

import java.time.LocalDate;

public record PetRequest(Long ownerId, String name, String species, LocalDate birthDate) {}