package com.petuniverse.vets.web;

import com.petuniverse.vets.domain.Vet;
import com.petuniverse.vets.service.VetService;
import com.petuniverse.vets.web.dto.VetCreateRequest;
import com.petuniverse.vets.web.dto.VetDetailResponse;
import com.petuniverse.vets.web.dto.VetResponse;
import com.petuniverse.vets.web.dto.VetUpdateRequest;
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
@RequestMapping("/api/vets")
public class VetController {

	private final VetService vetService;

	public VetController(VetService vetService) {
		this.vetService = vetService;
	}

	@GetMapping
	public java.util.List<VetResponse> list(@RequestParam(required = false) String specialty) {
		return vetService.findAll(specialty).stream().map(VetResponse::from).toList();
	}

	@GetMapping("/{id}")
	public VetResponse get(@PathVariable Long id) {
		return VetResponse.from(vetService.getById(id));
	}

	@GetMapping("/{id}/details")
	public VetDetailResponse details(@PathVariable Long id) {
		return vetService.getDetails(id);
	}

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public VetResponse create(@Valid @RequestBody VetCreateRequest request) {
		Vet vet = new Vet(request.email(), request.password(), request.fullName(), request.specialty());
		return VetResponse.from(vetService.create(vet));
	}

	@PutMapping("/{id}")
	public VetResponse update(@PathVariable Long id, @Valid @RequestBody VetUpdateRequest request) {
		return VetResponse.from(vetService.update(id, request.fullName(), request.specialty()));
	}

	@DeleteMapping("/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void delete(@PathVariable Long id) {
		vetService.delete(id);
	}
}