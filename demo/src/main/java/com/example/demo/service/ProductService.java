package com.example.demo.service;

import org.springframework.security.access.annotation.Secured;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import jakarta.annotation.security.RolesAllowed;

@Service
public class ProductService {

    // 1. PreAuthorize
    @PreAuthorize("hasRole('ADMIN')")
    public String deleteProduct(Long id) {
        return "Product " + id + " deleted successfully";
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public String viewProduct(Long id) {
        return "Viewing product " + id;
    }

    // 2. Secured
    @Secured("ROLE_ADMIN")
    public String updateProduct(Long id) {
        return "Product " + id + " updated successfully";
    }

    // 3. RolesAllowed
    @RolesAllowed("ADMIN")
    public String approveProduct(Long id) {
        return "Product " + id + " approved successfully";
    }
}