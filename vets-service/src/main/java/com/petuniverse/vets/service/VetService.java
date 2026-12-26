package com.petuniverse.vets.service;

import java.util.List;

import com.petuniverse.vets.domain.Vet;
import com.petuniverse.vets.repository.VetRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@Transactional
public class VetService {

	private final VetRepository vetRepository;

	public VetService(VetRepository vetRepository) {
		this.vetRepository = vetRepository;
	}

	@Transactional(readOnly = true)
	public List<Vet> findAll() {
		return vetRepository.findAll();
	}

	@Transactional(readOnly = true)
	public Vet getById(Long id) {
		return vetRepository.findById(id)
			.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Vet not found"));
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
		vetRepository.delete(getById(id));
	}
}