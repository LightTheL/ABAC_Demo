package com.example.abac.security;

// Enum representing user tiers for ABAC access control.
public enum Tier {
    FREE(0), PREMIUM(1), PRO(2);

    private final int rank;

    Tier(int rank) {
        this.rank = rank;
    }

    public int getRank() {
        return rank;
    }
}

