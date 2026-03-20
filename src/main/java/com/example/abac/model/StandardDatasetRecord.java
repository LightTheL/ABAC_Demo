package com.example.abac.model;

import com.example.abac.security.Tier;
import org.springframework.data.cassandra.core.mapping.Column;
import org.springframework.data.cassandra.core.mapping.PrimaryKey;
import org.springframework.data.cassandra.core.mapping.Table;

import java.time.Instant;

@Table("standard_dataset_record")
public class StandardDatasetRecord {

    @PrimaryKey
    private Integer id;

    private String name;

    @Column("created_by")
    private String createdBy;

    private String status;

    private Instant timestamp;

    private Tier tier;

    private String allegiance;

    @Column("entity_type")
    private String entityType;

    private double latitude;
    private double longitude;

    public StandardDatasetRecord() {
    }

    public StandardDatasetRecord(Integer id, String name, String createdBy, String status,
                                 Instant timestamp, Tier tier, String allegiance,
                                 String entityType, double latitude, double longitude) {
        this.id = id;
        this.name = name;
        this.createdBy = createdBy;
        this.status = status;
        this.timestamp = timestamp;
        this.tier = tier;
        this.allegiance = allegiance;
        this.entityType = entityType;
        this.latitude = latitude;
        this.longitude = longitude;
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

    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Instant getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(Instant timestamp) {
        this.timestamp = timestamp;
    }

    public Tier getTier() {
        return tier;
    }

    public void setTier(Tier tier) {
        this.tier = tier;
    }

    public String getAllegiance() {
        return allegiance;
    }

    public void setAllegiance(String allegiance) {
        this.allegiance = allegiance;
    }

    public String getEntityType() {
        return entityType;
    }

    public void setEntityType(String entityType) {
        this.entityType = entityType;
    }

    public double getLatitude() {
        return latitude;
    }

    public void setLatitude(double latitude) {
        this.latitude = latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public void setLongitude(double longitude) {
        this.longitude = longitude;
    }
}