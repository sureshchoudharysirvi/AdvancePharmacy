package com.example.demo2.controller;

import com.example.demo2.model.Medicine;
import com.example.demo2.service.MedicineService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/medicines")
@CrossOrigin
public class MedicineController {

    @Autowired
    private MedicineService service;

    // Helper method to check login
    private void checkSession(HttpSession session) {
        if (session.getAttribute("loggedIn") == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Please login to access this API.");
        }
    }

    @GetMapping
    public List<Medicine> getAll(HttpSession session) {
        checkSession(session);
        return service.getAllMedicines();
    }

    @GetMapping("/{id}")
    public Medicine getById(@PathVariable Long id, HttpSession session) {
        checkSession(session);
        return service.getMedicineById(id);
    }

    @PostMapping
    public Medicine create(@RequestBody Medicine medicine, HttpSession session) {
        checkSession(session);
        return service.saveMedicine(medicine);
    }

    @PutMapping
    public Medicine update(@RequestBody Medicine medicine, HttpSession session) {
        checkSession(session);
        return service.updateMedicine(medicine);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id, HttpSession session) {
        checkSession(session);
        return service.deleteMedicine(id);
    }
    @GetMapping("/barcode/{barcode}")
    @ResponseBody
    public Medicine getByBarcode(@PathVariable String barcode) {
        Medicine medicine = service.getMedicineByBarcode(barcode);
        if (medicine == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No medicine found for barcode: " + barcode);
        }
        return medicine;
    }


}
