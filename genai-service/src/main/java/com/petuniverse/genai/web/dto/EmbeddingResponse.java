package com.petuniverse.genai.web.dto;

import com.petuniverse.genai.domain.VectorEmbedding;

public record EmbeddingResponse(Long id, String sourceType, Long sourceId, String content) {

	public static EmbeddingResponse from(VectorEmbedding row) {
		return new EmbeddingResponse(row.getId(), row.getSourceType(), row.getSourceId(), row.getContent());
	}
}