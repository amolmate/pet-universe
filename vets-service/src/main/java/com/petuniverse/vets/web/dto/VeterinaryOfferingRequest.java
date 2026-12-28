package com.petuniverse.vets.web.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record VeterinaryOfferingRequest(
		@NotNull Long vetId,
		@NotBlank @Size(max = 120) String name,
		@Size(max = 2000) String description,
		@NotNull @DecimalMin("0.0") BigDecimal price) {}