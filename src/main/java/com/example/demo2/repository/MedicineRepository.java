package com.example.demo2.repository;

import com.example.demo2.model.Medicine;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface MedicineRepository extends JpaRepository<Medicine, Long> {
	List<Medicine> findByNameContainingIgnoreCase(String keyword);
	 Medicine findByBarcode(String barcode);
}
