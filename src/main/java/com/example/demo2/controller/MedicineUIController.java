package com.example.demo2.controller;

import com.example.demo2.model.Medicine;
import com.example.demo2.service.MedicineService;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/medicines")
public class MedicineUIController {

    @Autowired
    private MedicineService service;

    @GetMapping("/list")
    public String viewAllMedicines(Model model) {
        model.addAttribute("medicines", service.getAllMedicines());
        return "list-medicines";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("medicine", new Medicine());
        return "add-medicine";
    }

    @PostMapping("/save")
    public String saveMedicine(@Valid @ModelAttribute Medicine medicine,BindingResult result, Model model) {
        if (result.hasErrors()) {
            return "add-medicine"; // If validation fails, show form again
        }
        service.saveMedicine(medicine); // Save if valid
        return "redirect:/medicines/list"; // Redirect to list view
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("medicine", service.getMedicineById(id));
        return "add-medicine";
    }

    @GetMapping("/delete/{id}")
    public String deleteMedicine(@PathVariable Long id) {
        service.deleteMedicine(id);
        return "redirect:/medicines/list";
    }
    @GetMapping("/search")
    public String search(@RequestParam String keyword, Model model) {
        model.addAttribute("medicines", service.searchByName(keyword));
        return "list-medicines";
    }
}
