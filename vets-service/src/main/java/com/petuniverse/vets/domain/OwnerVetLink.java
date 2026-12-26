package com.petuniverse.vets.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(
	name = "owner_vet_links",
	uniqueConstraints = @UniqueConstraint(columnNames = { "owner_id", "vet_id" }))
public class OwnerVetLink {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(name = "owner_id", nullable = false)
	private Long ownerId;

	@Column(name = "vet_id", nullable = false)
	private Long vetId;

	protected OwnerVetLink() {
	}

	public OwnerVetLink(Long ownerId, Long vetId) {
		this.ownerId = ownerId;
		this.vetId = vetId;
	}

	public Long getId() {
		return id;
	}

	public Long getOwnerId() {
		return ownerId;
	}

	public Long getVetId() {
		return vetId;
	}
}