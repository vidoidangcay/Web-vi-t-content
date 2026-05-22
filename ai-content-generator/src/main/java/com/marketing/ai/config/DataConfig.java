package com.marketing.ai.config;

import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@Configuration
@EnableJpaRepositories(basePackages = "com.marketing.ai.repository")
@EntityScan(basePackages = "com.marketing.ai.model")
public class DataConfig {
}
