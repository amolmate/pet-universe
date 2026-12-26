package com.petuniverse.owner.service;

import java.util.List;

import com.petuniverse.owner.domain.Owner;
import com.petuniverse.owner.domain.OwnerRole;
import com.petuniverse.owner.repository.OwnerRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@Transactional
public class OwnerService {

	private final OwnerRepository ownerRepository;

	public OwnerService(OwnerRepository ownerRepository) {
		this.ownerRepository = ownerRepository;
	}

	@Transactional(readOnly = true)
	public List<Owner> findAllOwners() {
		return ownerRepository.findAll()
			.stream()
			.filter(owner -> owner.getRole() == OwnerRole.OWNER)
			.toList();
	}

	@Transactional(readOnly = true)
	public Owner getById(Long id) {
		return ownerRepository.findById(id)
			.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Owner not found"));
	}

	public Owner create(Owner owner) {
		if (owner.getRole() != OwnerRole.OWNER) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Use admin registration for ADMIN role");
		}
		if (ownerRepository.existsByEmail(owner.getEmail())) {
			throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already registered");
		}
		return ownerRepository.save(owner);
	}

	public Owner update(Long id, String firstName, String lastName) {
		Owner owner = getById(id);
		owner.setFirstName(firstName);
		owner.setLastName(lastName);
		return owner;
	}

	public void delete(Long id) {
		Owner owner = getById(id);
		if (owner.getRole() != OwnerRole.OWNER) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Cannot delete admin via owner API");
		}
		ownerRepository.delete(owner);
	}
}