package com.petuniverse.vets.web;

import com.petuniverse.vets.integration.PetsServiceClient;
import com.petuniverse.vets.service.OwnerVetService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/vets")
public class VetCareController {

	private final OwnerVetService ownerVetService;
	private final PetsServiceClient petsServiceClient;

	public VetCareController(OwnerVetService ownerVetService, PetsServiceClient petsServiceClient) {
		this.ownerVetService = ownerVetService;
		this.petsServiceClient = petsServiceClient;
	}

	/** Vet login flow: vet → linked owners → each owner's pets (via pets-service). */
	@GetMapping("/{vetId}/care-overview")
	public OwnerVetService.VetOwnerPetsView careOverview(@PathVariable Long vetId) {
		return ownerVetService.viewForVet(vetId, petsServiceClient::findPetIdsByOwnerId);
	}
}