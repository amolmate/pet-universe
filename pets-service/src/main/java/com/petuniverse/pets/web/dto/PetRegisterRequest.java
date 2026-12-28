package com.petuniverse.pets.web.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;

public record PetRegisterRequest(
		@NotNull Long ownerId,
		@NotBlank @Size(max = 80) String name,
		@NotBlank @Size(max = 60) String species,
		@PastOrPresent LocalDate birthDate,
		@Size(max = 2000) String notes) {}