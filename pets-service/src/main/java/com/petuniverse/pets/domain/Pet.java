package com.petuniverse.pets.domain;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "pets")
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Pet {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false)
	private Long ownerId;

	@Column(nullable = false)
	private String name;

	@Column(nullable = false)
	private String species;

	private LocalDate birthDate;

	@Column(length = 2000)
	private String notes;

	public Pet(Long ownerId, String name, String species, LocalDate birthDate) {
		this(ownerId, name, species, birthDate, null);
	}

	public Pet(Long ownerId, String name, String species, LocalDate birthDate, String notes) {
		this.ownerId = ownerId;
		this.name = name;
		this.species = species;
		this.birthDate = birthDate;
		this.notes = notes;
	}
}