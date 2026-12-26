package com.petuniverse.pets.web.dto;

import java.time.LocalDate;

import com.petuniverse.pets.domain.Pet;

public record PetResponse(Long id, Long ownerId, String name, String species, LocalDate birthDate) {

	public static PetResponse from(Pet pet) {
		return new PetResponse(pet.getId(), pet.getOwnerId(), pet.getName(), pet.getSpecies(), pet.getBirthDate());
	}
}