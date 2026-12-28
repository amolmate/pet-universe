package com.petuniverse.vets.service;

import java.util.List;

import com.petuniverse.vets.domain.Vet;
import com.petuniverse.vets.repository.OwnerVetLinkRepository;
import com.petuniverse.vets.repository.VetRepository;
import com.petuniverse.vets.repository.VeterinaryOfferingRepository;
import com.petuniverse.vets.web.dto.VetDetailResponse;
import com.petuniverse.vets.web.dto.VeterinaryOfferingResponse;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import org.springframework.web.server.ResponseStatusException;

@Service
@Transactional
public class VetService {

	private final VetRepository vetRepository;
	private final OwnerVetLinkRepository ownerVetLinkRepository;
	private final VeterinaryOfferingRepository offeringRepository;

	public VetService(
		VetRepository vetRepository,
		OwnerVetLinkRepository ownerVetLinkRepository,
		VeterinaryOfferingRepository offeringRepository) {
		this.vetRepository = vetRepository;
		this.ownerVetLinkRepository = ownerVetLinkRepository;
		this.offeringRepository = offeringRepository;
	}

	@Transactional(readOnly = true)
	public List<Vet> findAll(String specialty) {
		if (StringUtils.hasText(specialty)) {
			return vetRepository.findBySpecialtyContainingIgnoreCase(specialty.trim());
		}
		return vetRepository.findAll();
	}

	@Transactional(readOnly = true)
	public Vet getById(Long id) {
		return vetRepository.findById(id)
			.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Vet not found"));
	}

	@Transactional(readOnly = true)
	public VetDetailResponse getDetails(Long id) {
		Vet vet = getById(id);
		List<Long> ownerIds = ownerVetLinkRepository.findByVetId(id).stream()
			.map(link -> link.getOwnerId())
			.toList();
		List<VeterinaryOfferingResponse> services = offeringRepository.findByVetId(id)
			.stream()
			.map(VeterinaryOfferingResponse::from)
			.toList();
		return VetDetailResponse.of(vet, ownerIds, services);
	}

	public Vet create(Vet vet) {
		if (vetRepository.existsByEmail(vet.getEmail())) {
			throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already registered");
		}
		return vetRepository.save(vet);
	}

	public Vet update(Long id, String fullName, String specialty) {
		Vet vet = getById(id);
		vet.setFullName(fullName);
		vet.setSpecialty(specialty);
		return vet;
	}

	public void delete(Long id) {
		getById(id);
		offeringRepository.deleteByVetId(id);
		ownerVetLinkRepository.deleteByVetId(id);
		vetRepository.deleteById(id);
	}

	public void assertVetExists(Long vetId) {
		if (!vetRepository.existsById(vetId)) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Vet not found");
		}
	}
}