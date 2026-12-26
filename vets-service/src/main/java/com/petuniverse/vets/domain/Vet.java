package com.petuniverse.vets.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "vets")
public class Vet {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false, unique = true)
	private String email;

	@Column(nullable = false)
	private String password;

	@Column(nullable = false)
	private String fullName;

	@Column(nullable = false)
	private String specialty;

	protected Vet() {
	}

	public Vet(String email, String password, String fullName, String specialty) {
		this.email = email;
		this.password = password;
		this.fullName = fullName;
		this.specialty = specialty;
	}

	public Long getId() {
		return id;
	}

	public String getEmail() {
		return email;
	}

	public String getPassword() {
		return password;
	}

	public String getFullName() {
		return fullName;
	}

	public String getSpecialty() {
		return specialty;
	}

	public void setFullName(String fullName) {
		this.fullName = fullName;
	}

	public void setSpecialty(String specialty) {
		this.specialty = specialty;
	}
}