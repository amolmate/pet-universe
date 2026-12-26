package com.petuniverse.vets.web.dto;

import java.math.BigDecimal;

import com.petuniverse.vets.domain.VeterinaryOffering;

public record VeterinaryOfferingResponse(Long id, Long vetId, String name, String description, BigDecimal price) {

	public static VeterinaryOfferingResponse from(VeterinaryOffering offering) {
		return new VeterinaryOfferingResponse(
			offering.getId(),
			offering.getVetId(),
			offering.getName(),
			offering.getDescription(),
			offering.getPrice());
	}
}