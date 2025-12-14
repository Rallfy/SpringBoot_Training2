package com.example.chapter8.controller;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

public class MainController {
    // EX 1 + EX 2 + EX 3 (combined)
    // /home?name=Jane&color=blue
    @GetMapping("/home")
    public String home(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String color,
            Model model
    ) {
        // Defaults → EXERCISE 1 requirement
        String username = (name != null && !name.isBlank()) ? name : "Katy";
        String chosenColor = (color != null && !color.isBlank()) ? color : "red";

        model.addAttribute("username", username);
        model.addAttribute("color", chosenColor);

        return "home.html";
    }

    // EX 4 w using path variable
    @GetMapping("/home/color/{color}")
    public String homeWithPathColor(
            @PathVariable String color,
            @RequestParam(required = false) String name,
            Model model
    ) {
        String username = (name != null && !name.isBlank()) ? name : "Katy";

        model.addAttribute("username", username);
        model.addAttribute("color", color);

        return "home.html";
    }
}
