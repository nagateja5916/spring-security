
package com.example.demo.controller;

import com.example.demo.dto.ProductRequest;
import org.springframework.security.access.prepost.PostFilter;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.access.prepost.PreFilter;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    @GetMapping
    public String getProducts() {
        return "All products";
    }

    @GetMapping("/{id}")
    public String getProductById(@PathVariable int id) {
        return "Product ID: " + id;
    }

    @GetMapping("/admin")
    @PreAuthorize("hasRole('ADMIN')")
    public String adminProducts() {
        return "Only ADMIN can access this API";
    }

    @PostMapping("/filter")
    @PreFilter("filterObject.owner == authentication.name")
    public List<ProductRequest> filterProducts(
            @RequestBody List<ProductRequest> products) {

        return products;
    }

    @GetMapping("/filtered")
    @PostFilter("filterObject.owner == authentication.name")
    public List<ProductRequest> getFilteredProducts() {

        return List.of(
                new ProductRequest("Laptop", "teja"),
                new ProductRequest("Mobile", "admin"),
                new ProductRequest("Keyboard", "teja")
        );
    }


}
