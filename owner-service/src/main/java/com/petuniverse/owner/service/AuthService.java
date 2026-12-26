package com.petuniverse.owner.service;

import com.petuniverse.owner.domain.Owner;
import com.petuniverse.owner.domain.OwnerRole;
import com.petuniverse.owner.repository.OwnerRepository;
import com.petuniverse.owner.web.dto.LoginRequest;
import com.petuniverse.owner.web.dto.LoginResponse;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@Transactional(readOnly = true)
public class AuthService {

	private final OwnerRepository ownerRepository;

	public AuthService(OwnerRepository ownerRepository) {
		this.ownerRepository = ownerRepository;
	}

	public LoginResponse loginOwner(LoginRequest request) {
		return login(request, OwnerRole.OWNER);
	}

	public LoginResponse loginAdmin(LoginRequest request) {
		return login(request, OwnerRole.ADMIN);
	}

	private LoginResponse login(LoginRequest request, OwnerRole role) {
		Owner account = ownerRepository
			.findByEmailAndPasswordAndRole(request.email(), request.password(), role)
			.orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid credentials"));
		return new LoginResponse(account.getId(), account.getEmail(), account.getRole().name(), "session-" + account.getId());
	}
}