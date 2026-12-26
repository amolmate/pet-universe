package com.petuniverse.genai.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;

@Entity
@Table(name = "vector_embeddings")
public class VectorEmbedding {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false)
	private String sourceType;

	@Column(nullable = false)
	private Long sourceId;

	@Column(nullable = false, length = 4000)
	private String content;

	/** JSON array of floats; replace with pgvector / dedicated vector store in production. */
	@Lob
	@Column(nullable = false)
	private String embeddingVector;

	protected VectorEmbedding() {
	}

	public VectorEmbedding(String sourceType, Long sourceId, String content, String embeddingVector) {
		this.sourceType = sourceType;
		this.sourceId = sourceId;
		this.content = content;
		this.embeddingVector = embeddingVector;
	}

	public Long getId() {
		return id;
	}

	public String getSourceType() {
		return sourceType;
	}

	public Long getSourceId() {
		return sourceId;
	}

	public String getContent() {
		return content;
	}

	public String getEmbeddingVector() {
		return embeddingVector;
	}
}