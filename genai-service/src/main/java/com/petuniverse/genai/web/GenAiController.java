package com.petuniverse.genai.web;

import com.petuniverse.genai.service.GenAiService;
import com.petuniverse.genai.web.dto.EmbedRequest;
import com.petuniverse.genai.web.dto.EmbeddingResponse;
import com.petuniverse.genai.web.dto.QueryRequest;
import com.petuniverse.genai.web.dto.QueryResponse;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/genai")
public class GenAiController {

	private final GenAiService genAiService;

	public GenAiController(GenAiService genAiService) {
		this.genAiService = genAiService;
	}

	@PostMapping("/embeddings")
	@ResponseStatus(HttpStatus.CREATED)
	public EmbeddingResponse embed(@RequestBody EmbedRequest request) {
		return EmbeddingResponse.from(genAiService.embed(request));
	}

	@PostMapping("/query")
	public QueryResponse query(@RequestBody QueryRequest request) {
		return genAiService.query(request);
	}

	@GetMapping("/embeddings")
	public java.util.List<EmbeddingResponse> list(
		@RequestParam String sourceType,
		@RequestParam Long sourceId) {
		return genAiService.listForSource(sourceType, sourceId).stream().map(EmbeddingResponse::from).toList();
	}
}