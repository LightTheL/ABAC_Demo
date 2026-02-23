package com.example.abac.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 * MVC controller for the "standard" dataset section.
 *
 * This is a parallel navigation flow to the simple dataset pages.
 * For now it renders placeholder templates; later you can add more columns/fields
 * and an updated layout without impacting the simple demo or its tests.
 */
@Controller
@RequestMapping("/data/standard")
public class StandardDatasetController {

    @GetMapping({"", "/", "/home"})
    @PreAuthorize("isAuthenticated()")
    public String standardHome(Authentication auth, Model model) {
        model.addAttribute("username", auth != null ? auth.getName() : "anonymous");
        model.addAttribute("pageTitle", "Standard dataset");
        model.addAttribute("activeNav", "standard");
        return "standard-home";
    }

    @GetMapping("/dataset")
    @PreAuthorize("isAuthenticated()")
    public String standardDataset(Authentication auth, Model model) {
        model.addAttribute("username", auth != null ? auth.getName() : "anonymous");
        model.addAttribute("pageTitle", "Standard dataset");
        model.addAttribute("activeNav", "standard");
        return "standard-dataset";
    }

    @GetMapping("/free")
    @PreAuthorize("isAuthenticated()")
    public String standardFree(Authentication auth, Model model) {
        model.addAttribute("username", auth != null ? auth.getName() : "anonymous");
        model.addAttribute("pageTitle", "Standard dataset - FREE");
        model.addAttribute("activeNav", "standard");
        return "standard-tier";
    }

    @GetMapping("/premium")
    @PreAuthorize("isAuthenticated()")
    public String standardPremium(Authentication auth, Model model) {
        model.addAttribute("username", auth != null ? auth.getName() : "anonymous");
        model.addAttribute("pageTitle", "Standard dataset - PREMIUM");
        model.addAttribute("activeNav", "standard");
        return "standard-tier";
    }

    @GetMapping("/pro")
    @PreAuthorize("isAuthenticated()")
    public String standardPro(Authentication auth, Model model) {
        model.addAttribute("username", auth != null ? auth.getName() : "anonymous");
        model.addAttribute("pageTitle", "Standard dataset - PRO");
        model.addAttribute("activeNav", "standard");
        return "standard-tier";
    }
}

