package com.petuniverse.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.health.contributor.Health;
import org.springframework.boot.health.contributor.HealthIndicator;
import org.springframework.stereotype.Component;

@Component
public class ConfigCloudServerHealthIndicator implements HealthIndicator {

	private final String activeProfiles;

	public ConfigCloudServerHealthIndicator(@Value("${spring.profiles.active:native}") String activeProfiles) {
		this.activeProfiles = activeProfiles;
	}

	@Override
	public Health health() {
		return Health.up()
			.withDetail("backend", activeProfiles.contains("git") ? "git" : "native")
			.withDetail("hint", "GET /{application}/{profile} e.g. /owner-service/dev")
			.build();
	}
}