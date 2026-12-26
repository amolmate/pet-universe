package com.petuniverse.owner.repository;

import java.util.Optional;

import com.petuniverse.owner.domain.Owner;
import com.petuniverse.owner.domain.OwnerRole;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OwnerRepository extends JpaRepository<Owner, Long> {

	Optional<Owner> findByEmailAndPasswordAndRole(String email, String password, OwnerRole role);

	boolean existsByEmail(String email);
}