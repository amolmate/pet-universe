package com.petuniverse.vets.web;

import com.petuniverse.vets.service.OwnerVetService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/vets")
public class OwnerVetController {

	private final OwnerVetService ownerVetService;

	public OwnerVetController(OwnerVetService ownerVetService) {
		this.ownerVetService = ownerVetService;
	}

	@PostMapping("/{vetId}/owners/{ownerId}")
	@ResponseStatus(HttpStatus.CREATED)
	public java.util.Map<String, Object> link(@PathVariable Long vetId, @PathVariable Long ownerId) {
		var link = ownerVetService.link(ownerId, vetId);
		return java.util.Map.of("id", link.getId(), "ownerId", link.getOwnerId(), "vetId", link.getVetId());
	}

	@GetMapping("/{vetId}/owners")
	public java.util.List<Long> ownersForVet(@PathVariable Long vetId) {
		return ownerVetService.findOwnerIdsForVet(vetId);
	}

	@GetMapping("/owners/{ownerId}/vet-ids")
	public java.util.List<Long> vetsForOwner(@PathVariable Long ownerId) {
		return ownerVetService.findVetIdsForOwner(ownerId);
	}

	@DeleteMapping("/{vetId}/owners/{ownerId}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void unlink(@PathVariable Long vetId, @PathVariable Long ownerId) {
		ownerVetService.unlink(ownerId, vetId);
	}
}