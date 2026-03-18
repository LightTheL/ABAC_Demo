package com.example.abac.config;

import com.example.abac.repository.DatasetRecordRepository;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.cassandra.core.CassandraTemplate;

/**
 * Seeds demo data into Cassandra.
 */
@Configuration
@ConditionalOnProperty(prefix = "spring.data.cassandra", name = "keyspace-name")
public class CassandraSeedDataInitializer {

    @Bean
    public ApplicationRunner seedDatasetRecords(DatasetRecordRepository repository, CassandraTemplate template) {
        return args -> {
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
            
            template.getCqlOperations().execute("INSERT INTO dataset_record (id, name, tier) VALUES (1, 'Free sample 1', 'FREE')");
            template.getCqlOperations().execute("INSERT INTO dataset_record (id, name, tier) VALUES (2, 'Free sample 2', 'FREE')");
            template.getCqlOperations().execute("INSERT INTO dataset_record (id, name, tier) VALUES (3, 'Premium sample 1', 'PREMIUM')");
            template.getCqlOperations().execute("INSERT INTO dataset_record (id, name, tier) VALUES (4, 'Pro sample 1', 'PRO')");
        };
    }

    @Bean
    public ApplicationRunner seedStandardDatasetRecords(CassandraTemplate template) {
        return args -> {
            template.getCqlOperations().execute(
                    "CREATE TABLE IF NOT EXISTS standard_dataset_record (" +
                            "id int PRIMARY KEY, " +
                            "name text, " +
                            "created_by text, " +
                            "status text, " +
                            "timestamp timestamp, " +
                            "tier text" +
                            ")"
            );

            template.getCqlOperations().execute("INSERT INTO standard_dataset_record (id, name, created_by, status, timestamp, tier) VALUES (1, 'Std Free record 1', 'system', 'ACTIVE', toTimestamp(now()), 'FREE')");
            template.getCqlOperations().execute("INSERT INTO standard_dataset_record (id, name, created_by, status, timestamp, tier) VALUES (2, 'Std Premium record 1', 'system', 'ACTIVE', toTimestamp(now()), 'PREMIUM')");
            template.getCqlOperations().execute("INSERT INTO standard_dataset_record (id, name, created_by, status, timestamp, tier) VALUES (3, 'Std Pro record 1', 'system', 'ACTIVE', toTimestamp(now()), 'PRO')");
        };
    }
}
