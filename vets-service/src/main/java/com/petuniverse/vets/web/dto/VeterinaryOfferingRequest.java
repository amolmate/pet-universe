package com.petuniverse.vets.web.dto;

import java.math.BigDecimal;

public record VeterinaryOfferingRequest(Long vetId, String name, String description, BigDecimal price) {}