package com.petuniverse.owner.web;

import com.petuniverse.owner.service.AuthService;
import com.petuniverse.owner.web.dto.LoginRequest;
import com.petuniverse.owner.web.dto.LoginResponse;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

	private final AuthService authService;

	public AuthController(AuthService authService) {
		this.authService = authService;
	}

	@PostMapping("/owners/login")
	public LoginResponse ownerLogin(@RequestBody LoginRequest request) {
		return authService.loginOwner(request);
	}

	@PostMapping("/admin/login")
	public LoginResponse adminLogin(@RequestBody LoginRequest request) {
		return authService.loginAdmin(request);
	}
}