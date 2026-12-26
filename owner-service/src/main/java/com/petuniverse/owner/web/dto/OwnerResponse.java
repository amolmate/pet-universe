package com.petuniverse.owner.web.dto;

import com.petuniverse.owner.domain.Owner;

public record OwnerResponse(Long id, String email, String firstName, String lastName, String role) {

	public static OwnerResponse from(Owner owner) {
		return new OwnerResponse(
			owner.getId(),
			owner.getEmail(),
			owner.getFirstName(),
			owner.getLastName(),
			owner.getRole().name());
	}
}