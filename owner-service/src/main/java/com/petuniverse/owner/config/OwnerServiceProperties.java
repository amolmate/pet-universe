package com.petuniverse.owner.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.cloud.context.config.annotation.RefreshScope;

@RefreshScope
@ConfigurationProperties(prefix = "petuniverse.owner")
public class OwnerServiceProperties {

	private boolean demoDataEnabled = true;

	public boolean isDemoDataEnabled() {
		return demoDataEnabled;
	}

	public void setDemoDataEnabled(boolean demoDataEnabled) {
		this.demoDataEnabled = demoDataEnabled;
	}
}