package com.example.abac.model;

import com.example.abac.security.Tier;

public class DatasetRecord {
    private final long id;
    private final String name;
    private final Tier tier;

    public DatasetRecord(long id, String name, Tier tier) {
        this.id = id;
        this.name = name;
        this.tier = tier;
    }

    public long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Tier getTier() {
        return tier;
    }
}

