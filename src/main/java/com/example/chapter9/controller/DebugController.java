package com.example.chapter9.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DebugController {
    @GetMapping("/test")
    public String test() {
        return "OK";
    }


//    @GetMapping("/")
//    public String root() {
//        return "ROOT TEST";
//    }
}
