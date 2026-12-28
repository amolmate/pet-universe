package com.petuniverse.vets.config;

import java.math.BigDecimal;

import com.petuniverse.vets.domain.OwnerVetLink;
import com.petuniverse.vets.domain.Vet;
import com.petuniverse.vets.domain.VeterinaryOffering;
import com.petuniverse.vets.repository.OwnerVetLinkRepository;
import com.petuniverse.vets.repository.VetRepository;
import com.petuniverse.vets.repository.VeterinaryOfferingRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataLoader {

	@Bean
	CommandLineRunner seedVets(
		VetsServiceProperties properties,
		VetRepository vetRepository,
		OwnerVetLinkRepository ownerVetLinkRepository,
		VeterinaryOfferingRepository offeringRepository) {
		return args -> {
			if (!properties.isDemoDataEnabled() || vetRepository.count() > 0) {
				return;
			}
			Vet vet = vetRepository.save(new Vet("vet@petuniverse.com", "vet123", "Dr. Sam Rivera", "General Practice"));
			ownerVetLinkRepository.save(new OwnerVetLink(1L, vet.getId()));
			offeringRepository.save(
				new VeterinaryOffering(vet.getId(), "Wellness Exam", "Annual check-up", new BigDecimal("75.00")));
			offeringRepository.save(new VeterinaryOffering(
				vet.getId(), "Dental Cleaning", "Teeth cleaning under sedation", new BigDecimal("220.00")));
		};
	}
}