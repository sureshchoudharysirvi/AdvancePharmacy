package com.example.demo2.controller;

import com.example.demo2.model.Vendor;
import com.example.demo2.service.VendorService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/vendors")
public class VendorController {

    @Autowired
    private VendorService vendorService;

    // Show list of all vendors
    @GetMapping
    public String listVendors(Model model) {
        model.addAttribute("vendors", vendorService.getAllVendors());
        return "vendor/list"; // You'll create vendor/list.html
    }

    // Show form to add a new vendor
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("vendor", new Vendor());
        return "vendor/vendor-form"; // You'll create vendor/form.html
    }

    // Show form to edit an existing vendor
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Vendor vendor = vendorService.getVendorById(id);
        if (vendor == null) {
            return "redirect:/vendors";
        }
        model.addAttribute("vendor", vendor);
        return "vendor/vendor-form";
    }

    // Save a new or updated vendor
    @PostMapping("/save")
    public String saveVendor(@ModelAttribute @Valid Vendor vendor) {
        vendorService.saveVendor(vendor);
        return "redirect:/vendors";
    }

    // Delete a vendor
    @GetMapping("/delete/{id}")
    public String deleteVendor(@PathVariable Long id) {
        vendorService.deleteVendor(id);
        return "redirect:/vendors";
    }
}
