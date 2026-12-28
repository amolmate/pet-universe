package com.petuniverse.vets.repository;

import java.util.Optional;

import com.petuniverse.vets.domain.Vet;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VetRepository extends JpaRepository<Vet, Long> {

	Optional<Vet> findByEmailAndPassword(String email, String password);

	boolean existsByEmail(String email);

	java.util.List<Vet> findBySpecialtyContainingIgnoreCase(String specialty);
}