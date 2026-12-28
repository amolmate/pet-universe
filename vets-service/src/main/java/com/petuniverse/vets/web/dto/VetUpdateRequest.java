package com.petuniverse.vets.web.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record VetUpdateRequest(
		@NotBlank @Size(max = 120) String fullName,
		@NotBlank @Size(max = 80) String specialty) {}