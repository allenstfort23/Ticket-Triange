package com.tickettriage.ticket_triage;

import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.context.annotation.Bean;
import org.testcontainers.postgresql.PostgreSQLContainer;
import org.springframework.context.annotation.Import;

@TestConfiguration(proxyBeanMethods = false)
public class TestDatabaseConfiguration {
    @Bean
    @ServiceConnection
    PostgreSQLContainer postgre() {
        return  new PostgreSQLContainer("postgres:17");
    }
}
