package com.petuniverse.genai.web.dto;

public record QueryResponse(String answer, String sourceType, Long sourceId, String matchedContent) {}