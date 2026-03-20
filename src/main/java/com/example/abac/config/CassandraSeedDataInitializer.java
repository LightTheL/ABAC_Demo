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
            // Create table with the new fields (using DOUBLE for lat/long so decimals work)
            template.getCqlOperations().execute(
                    "CREATE TABLE IF NOT EXISTS standard_dataset_record (" +
                            "id int PRIMARY KEY, " +
                            "name text, " +
                            "created_by text, " +
                            "status text, " +
                            "timestamp timestamp, " +
                            "tier text, " +
                            "allegiance text, " +
                            "entity_type text, " +
                            "latitude double, " +
                            "longitude double" +
                            ")"
            );

            template.getCqlOperations().execute(
                    "INSERT INTO standard_dataset_record " +
                            "(id, name, created_by, status, timestamp, tier, allegiance, entity_type, latitude, longitude) " +
                            "VALUES (1, 'Std Free record 1', 'system', 'ACTIVE', toTimestamp(now()), 'FREE', 'blue', 'ship', 33.6, -118.5)"
            );
            template.getCqlOperations().execute(
                    "INSERT INTO standard_dataset_record " +
                            "(id, name, created_by, status, timestamp, tier, allegiance, entity_type, latitude, longitude) " +
                            "VALUES (2, 'Std Premium record 1', 'system', 'INACTIVE', toTimestamp(now()), 'PREMIUM', 'red', 'plane', 47.5, -125.0)"
            );
            template.getCqlOperations().execute(
                    "INSERT INTO standard_dataset_record " +
                            "(id, name, created_by, status, timestamp, tier, allegiance, entity_type, latitude, longitude) " +
                            "VALUES (3, 'Std Pro record 1', 'system', 'ACTIVE', toTimestamp(now()), 'PRO', 'blue', 'submarine', 40.45, -73.75)"
            );
            template.getCqlOperations().execute(
                    "INSERT INTO standard_dataset_record (id, name, created_by, status, timestamp, tier, allegiance, entity_type, latitude, longitude) " +
                            "VALUES (4, 'Std Free record 2', 'system', 'ACTIVE', toTimestamp(now()), 'FREE', 'blue', 'submarine', 39.95, -75.16)"
            );
            template.getCqlOperations().execute(
                    "INSERT INTO standard_dataset_record (id, name, created_by, status, timestamp, tier, allegiance, entity_type, latitude, longitude) " +
                            "VALUES (5, 'Std Premium record 2', 'system', 'INACTIVE', toTimestamp(now()), 'PREMIUM', 'red', 'submarine-longer', 30.36, -113.82)"
            );
            template.getCqlOperations().execute(
                    "INSERT INTO standard_dataset_record (id, name, created_by, status, timestamp, tier, allegiance, entity_type, latitude, longitude) " +
                            "VALUES (6, 'Std Free record 3', 'system', 'ACTIVE', toTimestamp(now()), 'FREE', 'blue', 'submarine', 27.47, -111.59)"
            );
            template.getCqlOperations().execute(
                    "INSERT INTO standard_dataset_record (id, name, created_by, status, timestamp, tier, allegiance, entity_type, latitude, longitude) " +
                            "VALUES (7, 'Std Premium record 3', 'system', 'INACTIVE', toTimestamp(now()), 'PREMIUM', 'red', 'plane', 44.95, -93.09)"
            );
            template.getCqlOperations().execute(
                    "INSERT INTO standard_dataset_record (id, name, created_by, status, timestamp, tier, allegiance, entity_type, latitude, longitude) " +
                            "VALUES (8, 'Std Pro record 2', 'system', 'ACTIVE', toTimestamp(now()), 'PRO', 'red', 'store', 41.88, -87.63)"
            );
            template.getCqlOperations().execute(
                    "INSERT INTO standard_dataset_record (id, name, created_by, status, timestamp, tier, allegiance, entity_type, latitude, longitude) " +
                            "VALUES (9, 'Std Pro record 3', 'system', 'ACTIVE', toTimestamp(now()), 'PRO', 'blue', 'store', 40.71, -74.01)"
            );
            template.getCqlOperations().execute(
                    "INSERT INTO standard_dataset_record (id, name, created_by, status, timestamp, tier, allegiance, entity_type, latitude, longitude) " +
                            "VALUES (10, 'Std Pro record 4', 'system', 'ACTIVE', toTimestamp(now()), 'PRO', 'blue', 'store', 34.05, -118.24)"
            );
        };
    }
}
