package com.example.abac.service;

import com.example.abac.model.StandardDatasetRecord;
import com.example.abac.repository.StandardDatasetRecordRepository;
import org.springframework.stereotype.Service;

import java.util.List;

// Service that reads the standard dataset records from Cassandra.
@Service
public class StandardDatasetService {

    private final StandardDatasetRecordRepository repository;

    public StandardDatasetService(StandardDatasetRecordRepository repository) {
        this.repository = repository;
    }

    public List<StandardDatasetRecord> findAll() {
        return repository.findAll();
    }
}

