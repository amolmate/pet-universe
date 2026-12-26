package com.petuniverse.pets.service;

import java.util.List;

import com.petuniverse.pets.domain.Pet;
import com.petuniverse.pets.repository.PetRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@Transactional
public class PetService {

	private final PetRepository petRepository;

	public PetService(PetRepository petRepository) {
		this.petRepository = petRepository;
	}

	@Transactional(readOnly = true)
	public List<Pet> findAll(Long ownerId) {
		if (ownerId != null) {
			return petRepository.findByOwnerId(ownerId);
		}
		return petRepository.findAll();
	}

	@Transactional(readOnly = true)
	public Pet getById(Long id) {
		return petRepository.findById(id)
			.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Pet not found"));
	}

	public Pet create(Pet pet) {
		return petRepository.save(pet);
	}

	public Pet update(Long id, String name, String species, java.time.LocalDate birthDate) {
		Pet pet = getById(id);
		pet.setName(name);
		pet.setSpecies(species);
		pet.setBirthDate(birthDate);
		return pet;
	}

	public void delete(Long id) {
		petRepository.delete(getById(id));
	}
}