package com.petuniverse.genai.service;

import java.util.List;
import java.util.Locale;

import com.petuniverse.genai.domain.VectorEmbedding;
import com.petuniverse.genai.repository.VectorEmbeddingRepository;
import com.petuniverse.genai.web.dto.EmbedRequest;
import com.petuniverse.genai.web.dto.QueryRequest;
import com.petuniverse.genai.web.dto.QueryResponse;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@Transactional
public class GenAiService {

	private final VectorEmbeddingRepository embeddingRepository;

	public GenAiService(VectorEmbeddingRepository embeddingRepository) {
		this.embeddingRepository = embeddingRepository;
	}

	public VectorEmbedding embed(EmbedRequest request) {
		String vector = stubEmbedding(request.content());
		VectorEmbedding row = new VectorEmbedding(request.sourceType(), request.sourceId(), request.content(), vector);
		return embeddingRepository.save(row);
	}

	@Transactional(readOnly = true)
	public QueryResponse query(QueryRequest request) {
		List<VectorEmbedding> all = embeddingRepository.findAll();
		if (all.isEmpty()) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No embeddings stored yet");
		}
		String needle = request.question().toLowerCase(Locale.ROOT);
		VectorEmbedding best = all.stream()
			.filter(row -> row.getContent().toLowerCase(Locale.ROOT).contains(needle))
			.findFirst()
			.orElse(all.get(0));
		return new QueryResponse(
			"Stub answer for: " + request.question(),
			best.getSourceType(),
			best.getSourceId(),
			best.getContent());
	}

	@Transactional(readOnly = true)
	public List<VectorEmbedding> listForSource(String sourceType, Long sourceId) {
		return embeddingRepository.findBySourceTypeAndSourceId(sourceType, sourceId);
	}

	private String stubEmbedding(String content) {
		int hash = content.hashCode();
		return "[" + hash + "," + (hash / 2) + "," + (hash / 3) + "]";
	}
}