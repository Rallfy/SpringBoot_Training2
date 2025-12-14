package com.example.chapter12.controller;

import com.example.chapter12.model.Purchase;
import com.example.chapter12.repo.PurchaseRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/purchase")
public class PurchaseController {

    private final PurchaseRepository repo;

    public PurchaseController(PurchaseRepository repo) {
        this.repo = repo;
    }

    @PostMapping
    public void store(@RequestBody Purchase purchase) {
        repo.store(purchase);
    }

    @GetMapping
    public List<Purchase> getAll() {
        return repo.findAll();
    }
}
