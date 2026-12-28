package com.petuniverse.vets.web.dto;

import java.util.List;

import com.petuniverse.vets.domain.Vet;

public record VetDetailResponse(
		Long id,
		String email,
		String fullName,
		String specialty,
		List<Long> linkedOwnerIds,
		List<VeterinaryOfferingResponse> veterinaryServices) {

	public static VetDetailResponse of(
		Vet vet, List<Long> linkedOwnerIds, List<VeterinaryOfferingResponse> services) {
		return new VetDetailResponse(
			vet.getId(),
			vet.getEmail(),
			vet.getFullName(),
			vet.getSpecialty(),
			linkedOwnerIds,
			services);
	}
}