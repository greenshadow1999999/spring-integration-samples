package org.springframework.integration.samples.loanbroker.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.ImportResource;

@Configuration
@ImportResource("classpath:META-INF/spring/integration/bootstrap-config/stubbed-loan-broker.xml")
public class IntegrationConfig {
}