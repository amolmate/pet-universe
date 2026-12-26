package com.petuniverse.owner.web;

import com.petuniverse.owner.domain.Owner;
import com.petuniverse.owner.domain.OwnerRole;
import com.petuniverse.owner.service.OwnerService;
import com.petuniverse.owner.web.dto.OwnerRequest;
import com.petuniverse.owner.web.dto.OwnerResponse;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/owners")
public class OwnerController {

	private final OwnerService ownerService;

	public OwnerController(OwnerService ownerService) {
		this.ownerService = ownerService;
	}

	@GetMapping
	public java.util.List<OwnerResponse> list() {
		return ownerService.findAllOwners().stream().map(OwnerResponse::from).toList();
	}

	@GetMapping("/{id}")
	public OwnerResponse get(@PathVariable Long id) {
		return OwnerResponse.from(ownerService.getById(id));
	}

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public OwnerResponse create(@RequestBody OwnerRequest request) {
		Owner owner = new Owner(
			request.email(),
			request.password(),
			request.firstName(),
			request.lastName(),
			OwnerRole.OWNER);
		return OwnerResponse.from(ownerService.create(owner));
	}

	@PutMapping("/{id}")
	public OwnerResponse update(@PathVariable Long id, @RequestBody OwnerRequest request) {
		return OwnerResponse.from(ownerService.update(id, request.firstName(), request.lastName()));
	}

	@DeleteMapping("/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void delete(@PathVariable Long id) {
		ownerService.delete(id);
	}
}