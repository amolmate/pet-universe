package com.petuniverse.vets.web.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record VetCreateRequest(
		@NotBlank @Email String email,
		@NotBlank @Size(min = 6, max = 100) String password,
		@NotBlank @Size(max = 120) String fullName,
		@NotBlank @Size(max = 80) String specialty) {}