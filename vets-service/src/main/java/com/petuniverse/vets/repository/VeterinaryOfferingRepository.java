package com.petuniverse.vets.repository;

import java.util.List;

import com.petuniverse.vets.domain.VeterinaryOffering;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VeterinaryOfferingRepository extends JpaRepository<VeterinaryOffering, Long> {

	List<VeterinaryOffering> findByVetId(Long vetId);

	void deleteByVetId(Long vetId);

	long countByVetId(Long vetId);
}