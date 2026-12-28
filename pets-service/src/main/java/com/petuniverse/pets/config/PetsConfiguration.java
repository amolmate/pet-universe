package com.petuniverse.pets.config;

import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableConfigurationProperties(PetsServiceProperties.class)
public class PetsConfiguration {}