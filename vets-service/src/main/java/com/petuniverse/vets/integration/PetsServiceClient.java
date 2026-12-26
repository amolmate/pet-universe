package com.petuniverse.vets.integration;

import java.util.List;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class PetsServiceClient {

	private final RestClient restClient;

	public PetsServiceClient(RestClient.Builder restClientBuilder) {
		this.restClient = restClientBuilder.baseUrl("http://pets-service").build();
	}

	public List<Long> findPetIdsByOwnerId(Long ownerId) {
		List<PetJson> pets = restClient.get()
			.uri(uriBuilder -> uriBuilder.path("/api/pets").queryParam("ownerId", ownerId).build())
			.retrieve()
			.body(new ParameterizedTypeReference<>() {});
		if (pets == null) {
			return List.of();
		}
		return pets.stream().map(PetJson::id).toList();
	}

	private record PetJson(Long id, Long ownerId, String name, String species, String birthDate) {}
}