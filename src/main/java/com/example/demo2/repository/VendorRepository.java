package com.example.demo2.repository;

import com.example.demo2.model.Vendor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VendorRepository extends JpaRepository<Vendor, Long> {
    // Optional: Add custom queries if needed
}
