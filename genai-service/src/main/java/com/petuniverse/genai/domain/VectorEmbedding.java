package com.petuniverse.genai.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "vector_embeddings")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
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

	@Lob
	@Column(nullable = false)
	private String embeddingVector;

	public VectorEmbedding(String sourceType, Long sourceId, String content, String embeddingVector) {
		this.sourceType = sourceType;
		this.sourceId = sourceId;
		this.content = content;
		this.embeddingVector = embeddingVector;
	}
}