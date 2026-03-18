package com.example.abac.controller;

import com.example.abac.model.DatasetRecord;
import com.example.abac.security.AbacService;
import com.example.abac.security.Tier;
import com.example.abac.service.DatasetService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;
import java.util.stream.Collectors;

/*
 * MVC controller for dataset viewing.
 *
 * Responsible for rendering pages that display dataset records and applying
 * tier-based ABAC rules.
 */
@Controller
@RequestMapping("/data/simple")
public class DatasetController {

    private final DatasetService datasetService;
    private final AbacService abacService;

    public DatasetController(DatasetService datasetService, AbacService abacService) {
        this.datasetService = datasetService;
        this.abacService = abacService;
    }

    // The main dataset page:
    // Lists all records visible to the user based on their attribute tier.
    @GetMapping("/dataset")
    @PreAuthorize("isAuthenticated()")
    public String datasetPage(Authentication auth, Model model) {
        List<DatasetRecord> visible = visibleRecordsFor(auth);

        model.addAttribute("username", auth != null ? auth.getName() : "anonymous");
        model.addAttribute("records", visible);
        model.addAttribute("pageTitle", "Dataset");
        model.addAttribute("activeNav", "dataset");

        return "dataset";
    }

    // -------------------------
    // HTML page endpoints for each tier
    // -------------------------

    @GetMapping("/free")
    @PreAuthorize("@abacService.hasTier(authentication, T(com.example.abac.security.Tier).FREE)")
    public String freePage(Authentication auth, Model model) {
        return tierPage(auth, model, Tier.FREE);
    }

    @GetMapping("/premium")
    @PreAuthorize("@abacService.hasTier(authentication, T(com.example.abac.security.Tier).PREMIUM)")
    public String premiumPage(Authentication auth, Model model) {
        return tierPage(auth, model, Tier.PREMIUM);
    }

    @GetMapping("/pro")
    @PreAuthorize("@abacService.hasTier(authentication, T(com.example.abac.security.Tier).PRO)")
    public String proPage(Authentication auth, Model model) {
        return tierPage(auth, model, Tier.PRO);
    }

    // Helper method to render a tier-specific simple page with records filtered by the required tier
    private String tierPage(Authentication auth, Model model, Tier required) {
        List<DatasetRecord> records = visibleRecordsFor(auth).stream()
                .filter(r -> r.getTier() == required)
                .collect(Collectors.toList());

        model.addAttribute("username", auth != null ? auth.getName() : "anonymous");
        model.addAttribute("records", records);
        model.addAttribute("requiredTier", required);
        model.addAttribute("pageTitle", required.name() + " records");
        model.addAttribute("activeNav", required.name().toLowerCase());

        return "tier";
    }

    // Helper method to filter dataset records based on the user's tier
    private List<DatasetRecord> visibleRecordsFor(Authentication auth) {
        return datasetService.findAll().stream()
                .filter(r -> abacService.hasTier(auth, r.getTier()))
                .collect(Collectors.toList());
    }
}
