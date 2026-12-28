package com.petuniverse.pets.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@ConfigurationProperties(prefix = "petuniverse.pets")
public class PetsServiceProperties {

	private boolean demoDataEnabled = true;
}