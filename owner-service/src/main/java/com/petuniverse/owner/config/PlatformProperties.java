package com.petuniverse.owner.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.cloud.context.config.annotation.RefreshScope;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@RefreshScope
@ConfigurationProperties(prefix = "petuniverse.platform")
public class PlatformProperties {

	private String name = "PetUniverse";

	private String environment = "unknown";

	private String configMessage = "local defaults";
}