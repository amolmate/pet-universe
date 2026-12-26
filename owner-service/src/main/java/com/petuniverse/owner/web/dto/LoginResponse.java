package com.petuniverse.owner.web.dto;

public record LoginResponse(Long userId, String email, String role, String token) {}