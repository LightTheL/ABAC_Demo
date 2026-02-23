package com.example.abac.controller;

import com.example.abac.model.DatasetRecord;
import com.example.abac.security.AbacService;
import com.example.abac.security.Tier;
import com.example.abac.service.DatasetService;
import org.springframework.http.MediaType;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/*
 * JSON API controller for the ABAC demo:
 *
 * Setups API endpoints that return JSON data that will be used by the frontend JavaScript code.
 */
@RestController
@RequestMapping
public class AbacController {

    private final DatasetService datasetService;
    private final AbacService abacService;

    public AbacController(DatasetService datasetService, AbacService abacService) {
        this.datasetService = datasetService;
        this.abacService = abacService;
    }

    // -------------------------
    // JSON API Endpoints
    // Includes 3 attribute levels from the lowest level to the highest level: free, premium, and pro
    // Each method sets up access information depending on the user's attribute tier using the helper method: setupForTier
    // -------------------------

    @GetMapping(value = "/api/data/free", produces = MediaType.APPLICATION_JSON_VALUE)
    @PreAuthorize("@abacService.hasTier(authentication, T(com.example.abac.security.Tier).FREE)")
    public Map<String, String> freeApi(Authentication auth) {
        return setupForTier(auth, Tier.FREE);
    }

    @GetMapping(value = "/api/data/premium", produces = MediaType.APPLICATION_JSON_VALUE)
    @PreAuthorize("@abacService.hasTier(authentication, T(com.example.abac.security.Tier).PREMIUM)")
    public Map<String, String> premiumApi(Authentication auth) {
        return setupForTier(auth, Tier.PREMIUM);
    }

    @GetMapping(value = "/api/data/pro", produces = MediaType.APPLICATION_JSON_VALUE)
    @PreAuthorize("@abacService.hasTier(authentication, T(com.example.abac.security.Tier).PRO)")
    public Map<String, String> proApi(Authentication auth) {
        return setupForTier(auth, Tier.PRO);
    }

    // Helper method to set up access information for a given tier
    private Map<String, String> setupForTier(Authentication auth, Tier tier) {
        Map<String, String> setup = new HashMap<>();
        setup.put("level", tier.name());
        setup.put("user", auth != null ? auth.getName() : "anonymous");
        setup.put("info", tier.name().toLowerCase() + " data");
        return setup;
    }

    // API endpoint to get all dataset records visible to the user
    @GetMapping(value = "/api/data/dataset", produces = MediaType.APPLICATION_JSON_VALUE)
    @PreAuthorize("isAuthenticated()")
    public List<DatasetRecord> datasetApi(Authentication auth) {
        return visibleRecordsFor(auth);
    }

    // Helper method to filter dataset records based on the user's tier
    private List<DatasetRecord> visibleRecordsFor(Authentication auth) {
        return datasetService.findAll().stream()
                .filter(r -> abacService.hasTier(auth, r.getTier()))
                .collect(Collectors.toList());
    }

    // -------------------------
    // JSON API Endpoints (simple namespace)
    // -------------------------

    @GetMapping(value = "/api/data/simple/free", produces = MediaType.APPLICATION_JSON_VALUE)
    @PreAuthorize("@abacService.hasTier(authentication, T(com.example.abac.security.Tier).FREE)")
    public Map<String, String> freeApiSimple(Authentication auth) {
        return setupForTier(auth, Tier.FREE);
    }

    @GetMapping(value = "/api/data/simple/premium", produces = MediaType.APPLICATION_JSON_VALUE)
    @PreAuthorize("@abacService.hasTier(authentication, T(com.example.abac.security.Tier).PREMIUM)")
    public Map<String, String> premiumApiSimple(Authentication auth) {
        return setupForTier(auth, Tier.PREMIUM);
    }

    @GetMapping(value = "/api/data/simple/pro", produces = MediaType.APPLICATION_JSON_VALUE)
    @PreAuthorize("@abacService.hasTier(authentication, T(com.example.abac.security.Tier).PRO)")
    public Map<String, String> proApiSimple(Authentication auth) {
        return setupForTier(auth, Tier.PRO);
    }

    @GetMapping(value = "/api/data/simple/dataset", produces = MediaType.APPLICATION_JSON_VALUE)
    @PreAuthorize("isAuthenticated()")
    public List<DatasetRecord> datasetApiSimple(Authentication auth) {
        return visibleRecordsFor(auth);
    }
}
