package com.example.abac.config;

import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.cassandra.core.CassandraTemplate;

/**
 * Ensures the dataset_record table exists on startup.
 */
@Configuration
@ConditionalOnProperty(prefix = "spring.data.cassandra", name = "keyspace-name")
@ConditionalOnBean(CassandraTemplate.class)
public class CassandraSchemaInitializer {

    @Bean
    public ApplicationRunner ensureDatasetTableExists(CassandraTemplate template) {
        return args -> template.getCqlOperations().execute(
                "CREATE TABLE IF NOT EXISTS dataset_record (" +
                        "id int PRIMARY KEY, " +
                        "name text, " +
                        "tier text" +
                        ")"
        );
    }
}
