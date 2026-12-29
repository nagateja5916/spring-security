package com.example.demo.controller;

import com.example.demo.service.ProductService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/service-products")
public class ServiceSecurityController {

    private final ProductService productService;

    public ServiceSecurityController(ProductService productService) {
        this.productService = productService;
    }

    @DeleteMapping("/{id}")
    public String deleteProduct(@PathVariable Long id) {
        return productService.deleteProduct(id);
    }

    @GetMapping("/{id}")
    public String viewProduct(@PathVariable Long id) {
        return productService.viewProduct(id);
    }

    @PutMapping("/{id}")
    public String updateProduct(@PathVariable Long id) {
        return productService.updateProduct(id);
    }

    @PostMapping("/{id}/approve")
    public String approveProduct(@PathVariable Long id) {
        return productService.approveProduct(id);
    }
}