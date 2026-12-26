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
	CommandLineRunner seedPets(PetRepository petRepository) {
		return args -> {
			if (petRepository.count() > 0) {
				return;
			}
			petRepository.save(new Pet(1L, "Buddy", "Dog", LocalDate.of(2020, 5, 12)));
			petRepository.save(new Pet(1L, "Mittens", "Cat", LocalDate.of(2022, 1, 3)));
		};
	}
}