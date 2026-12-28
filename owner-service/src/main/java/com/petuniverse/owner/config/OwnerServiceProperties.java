package com.petuniverse.owner.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.cloud.context.config.annotation.RefreshScope;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@RefreshScope
@ConfigurationProperties(prefix = "petuniverse.owner")
public class OwnerServiceProperties {

	private boolean demoDataEnabled = true;
}