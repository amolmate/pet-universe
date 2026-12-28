package com.petuniverse.vets.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@ConfigurationProperties(prefix = "petuniverse.vets")
public class VetsServiceProperties {

	private boolean demoDataEnabled = true;
}