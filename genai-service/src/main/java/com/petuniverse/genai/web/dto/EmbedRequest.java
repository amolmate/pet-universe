package com.petuniverse.genai.web.dto;

public record EmbedRequest(String sourceType, Long sourceId, String content) {}