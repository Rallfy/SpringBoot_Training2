package com.example.sqch7ex1;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class MainController {

    @RequestMapping("/home")
    public String home() {
        // Return the name of the HTML file
        return "home.html";
    }
}
