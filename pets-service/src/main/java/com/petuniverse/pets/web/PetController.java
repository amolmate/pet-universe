package com.petuniverse.pets.web;

import com.petuniverse.pets.domain.Pet;
import com.petuniverse.pets.service.PetService;
import com.petuniverse.pets.web.dto.PetRequest;
import com.petuniverse.pets.web.dto.PetResponse;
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
@RequestMapping("/api/pets")
public class PetController {

	private final PetService petService;

	public PetController(PetService petService) {
		this.petService = petService;
	}

	@GetMapping
	public java.util.List<PetResponse> list(@RequestParam(required = false) Long ownerId) {
		return petService.findAll(ownerId).stream().map(PetResponse::from).toList();
	}

	@GetMapping("/{id}")
	public PetResponse get(@PathVariable Long id) {
		return PetResponse.from(petService.getById(id));
	}

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public PetResponse create(@RequestBody PetRequest request) {
		Pet pet = new Pet(request.ownerId(), request.name(), request.species(), request.birthDate());
		return PetResponse.from(petService.create(pet));
	}

	@PutMapping("/{id}")
	public PetResponse update(@PathVariable Long id, @RequestBody PetRequest request) {
		return PetResponse.from(petService.update(id, request.name(), request.species(), request.birthDate()));
	}

	@DeleteMapping("/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void delete(@PathVariable Long id) {
		petService.delete(id);
	}
}