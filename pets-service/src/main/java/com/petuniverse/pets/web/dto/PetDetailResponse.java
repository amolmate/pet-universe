package com.petuniverse.pets.web.dto;

import com.petuniverse.pets.domain.Pet;
import com.petuniverse.pets.integration.OwnerServiceClient.OwnerSummary;

public record PetDetailResponse(
		PetResponse pet,
		OwnerSummary owner) {

	public static PetDetailResponse of(Pet pet, OwnerSummary owner) {
		return new PetDetailResponse(PetResponse.from(pet), owner);
	}
}