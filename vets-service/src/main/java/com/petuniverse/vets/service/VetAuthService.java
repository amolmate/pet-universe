package com.petuniverse.vets.service;

import com.petuniverse.vets.repository.VetRepository;
import com.petuniverse.vets.web.dto.LoginRequest;
import com.petuniverse.vets.web.dto.LoginResponse;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@Transactional(readOnly = true)
public class VetAuthService {

	private final VetRepository vetRepository;

	public VetAuthService(VetRepository vetRepository) {
		this.vetRepository = vetRepository;
	}

	public LoginResponse login(LoginRequest request) {
		var vet = vetRepository.findByEmailAndPassword(request.email(), request.password())
			.orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid credentials"));
		return new LoginResponse(vet.getId(), vet.getEmail(), "VET", "session-" + vet.getId());
	}
}