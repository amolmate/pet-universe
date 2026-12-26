package com.petuniverse.genai.repository;

import java.util.List;

import com.petuniverse.genai.domain.VectorEmbedding;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VectorEmbeddingRepository extends JpaRepository<VectorEmbedding, Long> {

	List<VectorEmbedding> findBySourceTypeAndSourceId(String sourceType, Long sourceId);
}