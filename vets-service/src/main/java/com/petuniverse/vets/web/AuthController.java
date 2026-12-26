package com.petuniverse.vets.web;

import com.petuniverse.vets.service.VetAuthService;
import com.petuniverse.vets.web.dto.LoginRequest;
import com.petuniverse.vets.web.dto.LoginResponse;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

	private final VetAuthService vetAuthService;

	public AuthController(VetAuthService vetAuthService) {
		this.vetAuthService = vetAuthService;
	}

	@PostMapping("/vets/login")
	public LoginResponse vetLogin(@RequestBody LoginRequest request) {
		return vetAuthService.login(request);
	}
}