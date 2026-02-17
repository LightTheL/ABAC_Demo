package com.example.abac.service;

import com.example.abac.model.DatasetRecord;
import com.example.abac.security.Tier;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// Simple service that provides dataset records with associated tiers.
@Service
public class DatasetService {

    private final List<DatasetRecord> records = new ArrayList<DatasetRecord>();

    public DatasetService() {
        // can include more data as needed
        records.add(new DatasetRecord(1, "Free sample 1", Tier.FREE));
        records.add(new DatasetRecord(2, "Free sample 2", Tier.FREE));
        records.add(new DatasetRecord(3, "Premium sample 1", Tier.PREMIUM));
        records.add(new DatasetRecord(4, "Pro sample 1", Tier.PRO));
    }

    // Returns all dataset records. The controller will filter these based on the user's tier.
    public List<DatasetRecord> findAll() {
        return Collections.unmodifiableList(records);
    }
}
