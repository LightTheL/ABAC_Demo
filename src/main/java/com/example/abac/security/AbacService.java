package com.example.abac.security;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.Optional;

// ABAC service that provides helper methods for evaluating access based on user attributes (tiers).
// If the user has the required tier or a higher tier, access is granted. Otherwise, access is denied.
@Service("abacService")
public class AbacService {

    public boolean hasTier(Authentication auth, Tier required) {
        if (required == null) {
            return false;
        }
        if (auth == null || !auth.isAuthenticated()) return false;

        Optional<Tier> highest = auth.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .map(this::authorityToTier)
                .filter(t -> t != null)
                .max(Comparator.comparingInt(Tier::getRank));

        return highest.map(t -> t.getRank() >= required.getRank()).orElse(false);
    }

    // Helper method to convert a Spring Security authority string to a Tier enum value.
    private Tier authorityToTier(String authority) {
        if (authority == null) return null;
        switch (authority) {
            case "TIER_FREE":
                return Tier.FREE;
            case "TIER_PREMIUM":
                return Tier.PREMIUM;
            case "TIER_PRO":
                return Tier.PRO;
            default:
                return null;
        }
    }
}
