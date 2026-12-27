package com.petuniverse.owner.config;

import com.petuniverse.owner.domain.Owner;
import com.petuniverse.owner.domain.OwnerRole;
import com.petuniverse.owner.repository.OwnerRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataLoader {

	@Bean
	CommandLineRunner seedOwners(OwnerRepository ownerRepository, OwnerServiceProperties properties) {
		return args -> {
			if (!properties.isDemoDataEnabled()) {
				return;
			}
			if (ownerRepository.count() > 0) {
				return;
			}
			ownerRepository.save(new Owner("owner@petuniverse.com", "owner123", "Jane", "Owner", OwnerRole.OWNER));
			ownerRepository.save(new Owner("admin@petuniverse.com", "admin123", "Alex", "Admin", OwnerRole.ADMIN));
		};
	}
}