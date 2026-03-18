-- Keyspace + table for ABAC demo dataset

CREATE KEYSPACE IF NOT EXISTS abac_demo
WITH replication = {'class': 'SimpleStrategy', 'replication_factor': 1};

USE abac_demo;

CREATE TABLE IF NOT EXISTS dataset_record (
  id int PRIMARY KEY,
  name text,
  tier text
);

-- Seed data (id values are fixed so repeated runs are deterministic)
INSERT INTO dataset_record (id, name, tier) VALUES (1, 'Free sample 1', 'FREE');
INSERT INTO dataset_record (id, name, tier) VALUES (2, 'Free sample 2', 'FREE');
INSERT INTO dataset_record (id, name, tier) VALUES (3, 'Premium sample 1', 'PREMIUM');
INSERT INTO dataset_record (id, name, tier) VALUES (4, 'Pro sample 1', 'PRO');

CREATE TABLE IF NOT EXISTS standard_dataset_record (
  id int PRIMARY KEY,
  name text,
  created_by text,
  status text,
  timestamp timestamp,
  tier text
);

-- Seed data for standard dataset
INSERT INTO standard_dataset_record (id, name, created_by, status, timestamp, tier)
VALUES (1, 'Std Free record 1', 'system', 'ACTIVE', toTimestamp(now()), 'FREE');
INSERT INTO standard_dataset_record (id, name, created_by, status, timestamp, tier)
VALUES (2, 'Std Premium record 1', 'system', 'ACTIVE', toTimestamp(now()), 'PREMIUM');
INSERT INTO standard_dataset_record (id, name, created_by, status, timestamp, tier)
VALUES (3, 'Std Pro record 1', 'system', 'ACTIVE', toTimestamp(now()), 'PRO');
