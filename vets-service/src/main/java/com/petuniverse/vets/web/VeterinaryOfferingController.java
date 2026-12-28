package com.petuniverse.vets.web;

import com.petuniverse.vets.domain.VeterinaryOffering;
import com.petuniverse.vets.service.VeterinaryOfferingService;
import com.petuniverse.vets.web.dto.VeterinaryOfferingRequest;
import com.petuniverse.vets.web.dto.VeterinaryOfferingResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/veterinary-services")
public class VeterinaryOfferingController {

	private final VeterinaryOfferingService offeringService;

	public VeterinaryOfferingController(VeterinaryOfferingService offeringService) {
		this.offeringService = offeringService;
	}

	@GetMapping
	public java.util.List<VeterinaryOfferingResponse> list(@RequestParam(required = false) Long vetId) {
		return offeringService.findAll(vetId).stream().map(VeterinaryOfferingResponse::from).toList();
	}

	@GetMapping("/{id}")
	public VeterinaryOfferingResponse get(@PathVariable Long id) {
		return VeterinaryOfferingResponse.from(offeringService.getById(id));
	}

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public VeterinaryOfferingResponse create(@Valid @RequestBody VeterinaryOfferingRequest request) {
		VeterinaryOffering offering = new VeterinaryOffering(
			request.vetId(),
			request.name(),
			request.description(),
			request.price());
		return VeterinaryOfferingResponse.from(offeringService.create(offering));
	}

	@PutMapping("/{id}")
	public VeterinaryOfferingResponse update(
		@PathVariable Long id,
		@Valid @RequestBody VeterinaryOfferingRequest request) {
		return VeterinaryOfferingResponse.from(
			offeringService.update(id, request.name(), request.description(), request.price()));
	}

	@DeleteMapping("/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void delete(@PathVariable Long id) {
		offeringService.delete(id);
	}
}