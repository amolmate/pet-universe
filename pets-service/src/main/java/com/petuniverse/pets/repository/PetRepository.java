package com.petuniverse.pets.repository;

import java.util.List;

import com.petuniverse.pets.domain.Pet;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PetRepository extends JpaRepository<Pet, Long> {

	List<Pet> findByOwnerId(Long ownerId);

	List<Pet> findByOwnerIdAndSpeciesContainingIgnoreCase(Long ownerId, String species);

	List<Pet> findBySpeciesContainingIgnoreCase(String species);
}