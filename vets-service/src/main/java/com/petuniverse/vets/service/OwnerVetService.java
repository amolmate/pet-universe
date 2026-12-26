package com.petuniverse.vets.service;

import java.util.List;

import com.petuniverse.vets.domain.OwnerVetLink;
import com.petuniverse.vets.repository.OwnerVetLinkRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@Transactional
public class OwnerVetService {

	private final OwnerVetLinkRepository ownerVetLinkRepository;

	public OwnerVetService(OwnerVetLinkRepository ownerVetLinkRepository) {
		this.ownerVetLinkRepository = ownerVetLinkRepository;
	}

	public OwnerVetLink link(Long ownerId, Long vetId) {
		if (ownerVetLinkRepository.findByOwnerIdAndVetId(ownerId, vetId).isPresent()) {
			throw new ResponseStatusException(HttpStatus.CONFLICT, "Owner already linked to vet");
		}
		return ownerVetLinkRepository.save(new OwnerVetLink(ownerId, vetId));
	}

	@Transactional(readOnly = true)
	public List<Long> findOwnerIdsForVet(Long vetId) {
		return ownerVetLinkRepository.findByVetId(vetId).stream().map(OwnerVetLink::getOwnerId).toList();
	}

	@Transactional(readOnly = true)
	public List<Long> findVetIdsForOwner(Long ownerId) {
		return ownerVetLinkRepository.findByOwnerId(ownerId).stream().map(OwnerVetLink::getVetId).toList();
	}

	@Transactional(readOnly = true)
	public VetOwnerPetsView viewForVet(Long vetId, java.util.function.Function<Long, List<Long>> petsByOwner) {
		List<Long> ownerIds = findOwnerIdsForVet(vetId);
		var ownersWithPets = ownerIds.stream()
			.map(ownerId -> new OwnerPetsSummary(ownerId, petsByOwner.apply(ownerId)))
			.toList();
		return new VetOwnerPetsView(vetId, ownersWithPets);
	}

	public record OwnerPetsSummary(Long ownerId, List<Long> petIds) {}

	public record VetOwnerPetsView(Long vetId, List<OwnerPetsSummary> owners) {}

	public void unlink(Long ownerId, Long vetId) {
		OwnerVetLink link = ownerVetLinkRepository.findByOwnerIdAndVetId(ownerId, vetId)
			.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Link not found"));
		ownerVetLinkRepository.delete(link);
	}
}