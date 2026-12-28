package com.petuniverse.vets.web;

import com.petuniverse.vets.service.VeterinaryOfferingService;
import com.petuniverse.vets.web.dto.VeterinaryOfferingResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/vets/{vetId}/veterinary-services")
public class VetVeterinaryServiceController {

	private final VeterinaryOfferingService offeringService;

	public VetVeterinaryServiceController(VeterinaryOfferingService offeringService) {
		this.offeringService = offeringService;
	}

	@GetMapping
	public java.util.List<VeterinaryOfferingResponse> listForVet(@PathVariable Long vetId) {
		return offeringService.findForVet(vetId).stream().map(VeterinaryOfferingResponse::from).toList();
	}
}