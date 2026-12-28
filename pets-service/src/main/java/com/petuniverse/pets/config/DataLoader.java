package com.petuniverse.pets.config;

import java.time.LocalDate;

import com.petuniverse.pets.domain.Pet;
import com.petuniverse.pets.repository.PetRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataLoader {

	@Bean
	CommandLineRunner seedPets(PetsServiceProperties properties, PetRepository petRepository) {
		return args -> {
			if (!properties.isDemoDataEnabled() || petRepository.count() > 0) {
				return;
			}
			petRepository.save(
				new Pet(1L, "Buddy", "Dog", LocalDate.of(2020, 5, 12), "Friendly golden retriever mix."));
			petRepository.save(new Pet(1L, "Mittens", "Cat", LocalDate.of(2022, 1, 3), "Indoor cat, shy with strangers."));
		};
	}
}