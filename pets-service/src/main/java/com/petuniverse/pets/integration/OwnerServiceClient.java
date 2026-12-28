package com.petuniverse.pets.integration;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class OwnerServiceClient {

	private final RestClient restClient;

	public OwnerServiceClient(RestClient.Builder restClientBuilder) {
		this.restClient = restClientBuilder.baseUrl("http://owner-service").build();
	}

	public boolean ownerExists(Long ownerId) {
		return fetchOwner(ownerId) != null;
	}

	public OwnerSummary fetchOwner(Long ownerId) {
		try {
			OwnerJson owner = restClient.get()
				.uri("/api/owners/{id}", ownerId)
				.retrieve()
				.body(OwnerJson.class);
			if (owner == null || owner.id() == null) {
				return null;
			}
			return new OwnerSummary(owner.id(), owner.email(), owner.firstName(), owner.lastName());
		}
		catch (org.springframework.web.client.RestClientException ex) {
			return null;
		}
	}

	public record OwnerSummary(Long id, String email, String firstName, String lastName) {}

	private record OwnerJson(Long id, String email, String firstName, String lastName, String role) {}
}