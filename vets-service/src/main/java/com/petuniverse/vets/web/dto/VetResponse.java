package com.petuniverse.vets.web.dto;

import com.petuniverse.vets.domain.Vet;

public record VetResponse(Long id, String email, String fullName, String specialty) {

	public static VetResponse from(Vet vet) {
		return new VetResponse(vet.getId(), vet.getEmail(), vet.getFullName(), vet.getSpecialty());
	}
}