package com.example.abac.repository;

import com.example.abac.model.StandardDatasetRecord;
import org.springframework.data.cassandra.repository.CassandraRepository;

public interface StandardDatasetRecordRepository extends CassandraRepository<StandardDatasetRecord, Integer> {
}

