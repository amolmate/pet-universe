package com.petuniverse.vets.domain;

import java.math.BigDecimal;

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
@Table(name = "veterinary_services")
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class VeterinaryOffering {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false)
	private Long vetId;

	@Column(nullable = false)
	private String name;

	@Column(length = 2000)
	private String description;

	@Column(nullable = false)
	private BigDecimal price;

	public VeterinaryOffering(Long vetId, String name, String description, BigDecimal price) {
		this.vetId = vetId;
		this.name = name;
		this.description = description;
		this.price = price;
	}
}