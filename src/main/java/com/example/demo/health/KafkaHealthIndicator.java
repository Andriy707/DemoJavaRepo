package com.example.demo.health;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.admin.AdminClient;
import org.apache.kafka.clients.admin.AdminClientConfig;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.actuate.health.Health;
import org.springframework.boot.actuate.health.HealthIndicator;
import org.springframework.stereotype.Component;

import java.util.Properties;
import java.util.concurrent.TimeUnit;

/**
 * Custom health indicator for Kafka connectivity.
 * Checks if Kafka cluster is reachable.
 */
@Component
@Slf4j
@RequiredArgsConstructor
public class KafkaHealthIndicator implements HealthIndicator {

    @Value("${spring.kafka.bootstrap-servers}")
    private String bootstrapServers;

    @Override
    public Health health() {
        try {
            Properties config = new Properties();
            config.put(AdminClientConfig.BOOTSTRAP_SERVERS_CONFIG, bootstrapServers);
            config.put(AdminClientConfig.REQUEST_TIMEOUT_MS_CONFIG, "2000");
            config.put(AdminClientConfig.DEFAULT_API_TIMEOUT_MS_CONFIG, "2000");

            try (AdminClient adminClient = AdminClient.create(config)) {
                // Try to list topics to verify connectivity
                adminClient.listTopics().names().get(2, TimeUnit.SECONDS);
                
                log.debug("Kafka health check: UP");
                return Health.up()
                        .withDetail("bootstrapServers", bootstrapServers)
                        .withDetail("status", "Kafka cluster is reachable")
                        .build();
            }
        } catch (Exception e) {
            log.error("Kafka health check failed: {}", e.getMessage());
            return Health.down()
                    .withDetail("bootstrapServers", bootstrapServers)
                    .withDetail("error", e.getMessage())
                    .withDetail("status", "Kafka cluster is not reachable")
                    .build();
        }
    }
}

