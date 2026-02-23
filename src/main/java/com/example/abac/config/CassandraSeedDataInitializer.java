package com.example.abac.config;

import com.example.abac.model.DatasetRecord;
import com.example.abac.repository.DatasetRecordRepository;
import com.example.abac.security.Tier;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.data.cassandra.core.CassandraTemplate;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Arrays;

/**
 * Seeds demo data into Cassandra if the dataset_record table is empty.
 */
@Configuration
@ConditionalOnProperty(prefix = "spring.data.cassandra", name = "keyspace-name")
public class CassandraSeedDataInitializer {

    private static final Logger log = LoggerFactory.getLogger(CassandraSeedDataInitializer.class);

    @Bean
    @Order(100)
    public ApplicationRunner seedDatasetRecords(DatasetRecordRepository repository, CassandraTemplate template) {
        return args -> {
            try {
                // Make sure table exists (no-op if it does)
                template.getCqlOperations().execute(
                        "CREATE TABLE IF NOT EXISTS dataset_record (" +
                                "id int PRIMARY KEY, " +
                                "name text, " +
                                "tier text" +
                                ")"
                );

                long count = repository.count();
                if (count > 0) {
                    return;
                }

                // Insert via CQL to avoid any mapping timing issues.
                template.getCqlOperations().execute("INSERT INTO dataset_record (id, name, tier) VALUES (1, 'Free sample 1', 'FREE')");
                template.getCqlOperations().execute("INSERT INTO dataset_record (id, name, tier) VALUES (2, 'Free sample 2', 'FREE')");
                template.getCqlOperations().execute("INSERT INTO dataset_record (id, name, tier) VALUES (3, 'Premium sample 1', 'PREMIUM')");
                template.getCqlOperations().execute("INSERT INTO dataset_record (id, name, tier) VALUES (4, 'Pro sample 1', 'PRO')");

            } catch (Exception e) {
                log.warn("Cassandra seed: failed to seed demo data (app will run but dataset may be empty)", e);
            }
        };
    }
}
