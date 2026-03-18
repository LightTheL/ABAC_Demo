package com.example.abac.controller;

import com.example.abac.model.StandardDatasetRecord;
import com.example.abac.security.AbacService;
import com.example.abac.security.Tier;
import com.example.abac.service.StandardDatasetService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;
import java.util.stream.Collectors;


// MVC controller for the "standard" dataset section.
@Controller
@RequestMapping("/data/standard")
public class StandardDatasetController {

    private final StandardDatasetService standardDatasetService;
    private final AbacService abacService;

    public StandardDatasetController(StandardDatasetService standardDatasetService, AbacService abacService) {
        this.standardDatasetService = standardDatasetService;
        this.abacService = abacService;
    }

    @GetMapping({"", "/", "/home"})
    @PreAuthorize("isAuthenticated()")
    public String standardHome(Authentication auth, Model model) {
        model.addAttribute("username", auth != null ? auth.getName() : "anonymous");
        model.addAttribute("pageTitle", "Standard dataset");
        model.addAttribute("activeNav", "standard");
        return "standard-home";
    }

    // The main standard dataset page:
    // Lists all records visible to the user based on their attribute tier.
    @GetMapping("/dataset")
    @PreAuthorize("isAuthenticated()")
    public String standardDataset(Authentication auth, Model model) {
        List<StandardDatasetRecord> visible = visibleRecordsFor(auth);
        model.addAttribute("username", auth != null ? auth.getName() : "anonymous");
        model.addAttribute("records", visible);
        model.addAttribute("pageTitle", "Standard dataset");
        model.addAttribute("activeNav", "standard");
        return "standard-dataset";
    }

    // -------------------------
    // HTML page endpoints for each tier
    // -------------------------

    @GetMapping("/free")
    @PreAuthorize("@abacService.hasTier(authentication, T(com.example.abac.security.Tier).FREE)")
    public String standardFree(Authentication auth, Model model) {
        return standardTier(auth, model, Tier.FREE);
    }

    @GetMapping("/premium")
    @PreAuthorize("@abacService.hasTier(authentication, T(com.example.abac.security.Tier).PREMIUM)")
    public String standardPremium(Authentication auth, Model model) {
        return standardTier(auth, model, Tier.PREMIUM);
    }

    @GetMapping("/pro")
    @PreAuthorize("@abacService.hasTier(authentication, T(com.example.abac.security.Tier).PRO)")
    public String standardPro(Authentication auth, Model model) {
        return standardTier(auth, model, Tier.PRO);
    }

    // Helper method to render a tier-specific standard page with records filtered by the required tier
    private String standardTier(Authentication auth, Model model, Tier required) {
        List<StandardDatasetRecord> records = visibleRecordsFor(auth).stream()
                .filter(r -> r.getTier() == required)
                .collect(Collectors.toList());

        model.addAttribute("username", auth != null ? auth.getName() : "anonymous");
        model.addAttribute("records", records);
        model.addAttribute("requiredTier", required);
        model.addAttribute("pageTitle", "Standard dataset - " + required.name());
        model.addAttribute("activeNav", "standard");
        return "standard-tier";
    }

    // Helper method to filter dataset records based on the user's tier
    private List<StandardDatasetRecord> visibleRecordsFor(Authentication auth) {
        return standardDatasetService.findAll().stream()
                .filter(r -> abacService.hasTier(auth, r.getTier()))
                .collect(Collectors.toList());
    }
}

