package com.petuniverse.vets.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(
	name = "owner_vet_links",
	uniqueConstraints = @UniqueConstraint(columnNames = { "owner_id", "vet_id" }))
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class OwnerVetLink {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(name = "owner_id", nullable = false)
	private Long ownerId;

	@Column(name = "vet_id", nullable = false)
	private Long vetId;

	public OwnerVetLink(Long ownerId, Long vetId) {
		this.ownerId = ownerId;
		this.vetId = vetId;
	}
}