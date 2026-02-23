package com.example.abac.model;

import com.example.abac.security.Tier;
import org.springframework.data.cassandra.core.mapping.PrimaryKey;
import org.springframework.data.cassandra.core.mapping.Table;

@Table("dataset_record")
public class DatasetRecord {

    @PrimaryKey
    private Integer id;

    private String name;

    private Tier tier;

    public DatasetRecord() {
        // required by Spring Data
    }

    public DatasetRecord(Integer id, String name, Tier tier) {
        this.id = id;
        this.name = name;
        this.tier = tier;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Tier getTier() {
        return tier;
    }

    public void setTier(Tier tier) {
        this.tier = tier;
    }
}
