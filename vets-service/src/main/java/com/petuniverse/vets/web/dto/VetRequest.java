package com.petuniverse.vets.web.dto;

public record VetRequest(String email, String password, String fullName, String specialty) {}