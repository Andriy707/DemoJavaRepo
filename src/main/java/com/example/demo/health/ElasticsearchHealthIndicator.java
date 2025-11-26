package com.example.demo.health;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.actuate.health.Health;
import org.springframework.boot.actuate.health.HealthIndicator;
import org.springframework.data.elasticsearch.client.elc.ElasticsearchTemplate;
import org.springframework.stereotype.Component;

/**
 * Custom health indicator for Elasticsearch connectivity.
 * Checks if Elasticsearch cluster is reachable.
 */
@Component
@Slf4j
@RequiredArgsConstructor
public class ElasticsearchHealthIndicator implements HealthIndicator {

    private final ElasticsearchTemplate elasticsearchTemplate;

    @Value("${spring.elasticsearch.uris}")
    private String elasticsearchUri;

    @Override
    public Health health() {
        try {
            // Try to ping Elasticsearch
            if (elasticsearchTemplate.indexOps(org.springframework.data.elasticsearch.core.IndexInformation.class).exists()) {
                // If we can check index operations, Elasticsearch is reachable
                log.debug("Elasticsearch health check: UP");
                return Health.up()
                        .withDetail("uri", elasticsearchUri)
                        .withDetail("status", "Elasticsearch cluster is reachable")
                        .build();
            } else {
                log.debug("Elasticsearch health check: UP (no index check)");
                return Health.up()
                        .withDetail("uri", elasticsearchUri)
                        .withDetail("status", "Elasticsearch cluster is reachable")
                        .build();
            }
        } catch (Exception e) {
            log.error("Elasticsearch health check failed: {}", e.getMessage());
            return Health.down()
                    .withDetail("uri", elasticsearchUri)
                    .withDetail("error", e.getMessage())
                    .withDetail("status", "Elasticsearch cluster is not reachable")
                    .build();
        }
    }
}

