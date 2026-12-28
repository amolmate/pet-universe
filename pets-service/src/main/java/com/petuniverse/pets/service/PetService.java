package com.petuniverse.pets.service;

import java.time.LocalDate;
import java.util.List;

import com.petuniverse.pets.domain.Pet;
import com.petuniverse.pets.integration.OwnerServiceClient;
import com.petuniverse.pets.repository.PetRepository;
import com.petuniverse.pets.web.dto.PetDetailResponse;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import org.springframework.web.server.ResponseStatusException;

@Service
@Transactional
public class PetService {

	private final PetRepository petRepository;
	private final OwnerServiceClient ownerServiceClient;

	public PetService(PetRepository petRepository, OwnerServiceClient ownerServiceClient) {
		this.petRepository = petRepository;
		this.ownerServiceClient = ownerServiceClient;
	}

	@Transactional(readOnly = true)
	public List<Pet> findAll(Long ownerId, String species) {
		String speciesFilter = StringUtils.hasText(species) ? species.trim() : null;
		if (ownerId != null && speciesFilter != null) {
			return petRepository.findByOwnerIdAndSpeciesContainingIgnoreCase(ownerId, speciesFilter);
		}
		if (ownerId != null) {
			return petRepository.findByOwnerId(ownerId);
		}
		if (speciesFilter != null) {
			return petRepository.findBySpeciesContainingIgnoreCase(speciesFilter);
		}
		return petRepository.findAll();
	}

	@Transactional(readOnly = true)
	public Pet getById(Long id) {
		return petRepository.findById(id)
			.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Pet not found"));
	}

	@Transactional(readOnly = true)
	public PetDetailResponse getDetails(Long id) {
		Pet pet = getById(id);
		return PetDetailResponse.of(pet, ownerServiceClient.fetchOwner(pet.getOwnerId()));
	}

	public Pet register(Pet pet) {
		assertOwnerExists(pet.getOwnerId());
		return petRepository.save(pet);
	}

	public Pet update(Long id, String name, String species, LocalDate birthDate, String notes) {
		Pet pet = getById(id);
		pet.setName(name);
		pet.setSpecies(species);
		pet.setBirthDate(birthDate);
		pet.setNotes(notes);
		return pet;
	}

	public void delete(Long id) {
		petRepository.delete(getById(id));
	}

	private void assertOwnerExists(Long ownerId) {
		if (!ownerServiceClient.ownerExists(ownerId)) {
			throw new ResponseStatusException(
				HttpStatus.BAD_REQUEST,
				"Owner not found in owner-service (id=" + ownerId + ")");
		}
	}
}