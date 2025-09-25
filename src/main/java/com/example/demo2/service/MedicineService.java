package com.example.demo2.service;

import com.example.demo2.model.Medicine;
import com.example.demo2.repository.MedicineRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MedicineService {

    @Autowired
    private MedicineRepository repository;

    public List<Medicine> getAllMedicines() {
        return repository.findAll();
    }

    public Medicine getMedicineById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Medicine saveMedicine(Medicine medicine) {
        return repository.save(medicine);
    }

    public String deleteMedicine(Long id) {
        repository.deleteById(id);
        return "Deleted Medicine with ID: " + id;
    }
    

    public Medicine updateMedicine(Medicine medicine) {
        return repository.save(medicine);
    }
    public List<Medicine> searchByName(String keyword) {
        return repository.findByNameContainingIgnoreCase(keyword);
    }

 
    public Medicine getMedicineByBarcode(String barcode) {
        return repository.findByBarcode(barcode);
    }

}
