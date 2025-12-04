package com.example.chapter8.service;

import com.example.chapter8.model.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

public class ProductService {
    private final List<Product> products = new ArrayList<>();

    public void addProduct(Product p) {
        products.add(p);
    }

    public List<Product> findAll() {
        return products;
    }
}
