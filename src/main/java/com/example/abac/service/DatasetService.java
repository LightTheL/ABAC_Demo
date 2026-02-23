package com.example.abac.service;

import com.example.abac.model.DatasetRecord;
import com.example.abac.repository.DatasetRecordRepository;
import org.springframework.stereotype.Service;

import java.util.List;

// Service that reads dataset records from Cassandra.
@Service
public class DatasetService {

    private final DatasetRecordRepository repository;

    public DatasetService(DatasetRecordRepository repository) {
        this.repository = repository;
    }

    public List<DatasetRecord> findAll() {
        return repository.findAll();
    }
}
