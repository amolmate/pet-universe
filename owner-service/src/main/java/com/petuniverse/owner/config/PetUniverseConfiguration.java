package com.petuniverse.owner.config;

import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableConfigurationProperties({ PlatformProperties.class, OwnerServiceProperties.class })
public class PetUniverseConfiguration {}