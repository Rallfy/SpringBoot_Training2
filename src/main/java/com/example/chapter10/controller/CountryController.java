package com.example.chapter10.controller;


import com.example.chapter10.model.Country;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class CountryController {
    
    
    
    @GetMapping("/france")
    public Country france(){
        return Country.of("France", 10);
    }

    @GetMapping("/countries")
    public List<Country> getAllCountries(){
        List<Country> countries = new ArrayList<>();
        countries.add(Country.of("France", 10));
        countries.add(Country.of("Sapain", 20));

        return countries;
    }

    @GetMapping("/france-details")
    public ResponseEntity<Country> franceWithDetails(){
        Country country = new  Country("France", 10);
        return ResponseEntity
            .status(HttpStatus.ACCEPTED)
                .header("contnent", "Europe")
                .header("capital", "Paris")
                .header("favorite_food", "Wine")
                .body(country);
    }
}
