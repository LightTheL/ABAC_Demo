package com.example.abac.repository;

import com.example.abac.model.DatasetRecord;
import org.springframework.data.cassandra.repository.CassandraRepository;

public interface DatasetRecordRepository extends CassandraRepository<DatasetRecord, Integer> {
}
