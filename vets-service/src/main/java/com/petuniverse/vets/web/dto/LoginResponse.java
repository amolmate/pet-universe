package com.petuniverse.vets.web.dto;

public record LoginResponse(Long userId, String email, String role, String token) {}