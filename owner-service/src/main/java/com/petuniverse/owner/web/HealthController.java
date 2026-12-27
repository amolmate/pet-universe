package com.petuniverse.owner.web;

import com.petuniverse.owner.config.PlatformProperties;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class HealthController {

	private final String serviceName;
	private final PlatformProperties platformProperties;
	private final Environment environment;

	public HealthController(
		@Value("${spring.application.name}") String serviceName,
		PlatformProperties platformProperties,
		Environment environment) {
		this.serviceName = serviceName;
		this.platformProperties = platformProperties;
		this.environment = environment;
	}

	@GetMapping("/health")
	public java.util.Map<String, Object> health() {
		return java.util.Map.of(
			"ok", true,
			"service", serviceName,
			"platform", platformProperties.getName(),
			"environment", platformProperties.getEnvironment(),
			"configMessage", platformProperties.getConfigMessage(),
			"activeProfiles", java.util.Arrays.asList(environment.getActiveProfiles()));
	}
}