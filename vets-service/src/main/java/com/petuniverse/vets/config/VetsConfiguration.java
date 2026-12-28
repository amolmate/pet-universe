package com.petuniverse.vets.config;

import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableConfigurationProperties(VetsServiceProperties.class)
public class VetsConfiguration {}