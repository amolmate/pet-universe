package com.petuniverse.vets.repository;

import java.util.List;
import java.util.Optional;

import com.petuniverse.vets.domain.OwnerVetLink;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OwnerVetLinkRepository extends JpaRepository<OwnerVetLink, Long> {

	List<OwnerVetLink> findByVetId(Long vetId);

	List<OwnerVetLink> findByOwnerId(Long ownerId);

	Optional<OwnerVetLink> findByOwnerIdAndVetId(Long ownerId, Long vetId);

	void deleteByVetId(Long vetId);
}