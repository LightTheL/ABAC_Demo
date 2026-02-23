package com.example.abac.controller;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

/*
 * MVC controller for the general site pages (navigation + login/denied UX).
 */
@Controller
public class HomeController {

    @GetMapping("/")
    public String home(Authentication auth, Model model) {
        if (auth != null && auth.isAuthenticated()) {
            model.addAttribute("username", auth.getName());
        }
        model.addAttribute("pageTitle", "ABAC Demo");
        return "home";
    }

    @GetMapping("/login")
    public String login(Model model) {
        model.addAttribute("pageTitle", "Login");
        // username intentionally omitted on login page (not authenticated yet)
        return "login";
    }

    @GetMapping("/denied")
    public String denied(Authentication auth, Model model) {
        if (auth != null && auth.isAuthenticated()) {
            model.addAttribute("username", auth.getName());
        } else {
            model.addAttribute("username", "anonymous");
        }
        model.addAttribute("pageTitle", "Access denied");
        return "denied";
    }

    @GetMapping("/data")
    public String dataHome(Authentication auth, Model model) {
        if (auth != null && auth.isAuthenticated()) {
            model.addAttribute("username", auth.getName());
        }
        model.addAttribute("pageTitle", "Datasets");
        model.addAttribute("activeNav", "data");
        return "data-home";
    }
}
