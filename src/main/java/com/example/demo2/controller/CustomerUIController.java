package com.example.demo2.controller;

import com.example.demo2.model.Customer;
import com.example.demo2.service.CustomerService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/customers")
public class CustomerUIController {

    @Autowired
    private CustomerService service;

    @GetMapping("/list")
    public String viewAllCustomers(Model model) {
        model.addAttribute("customers", service.getAllCustomers());
        return "list-customers";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("customer", new Customer());
        return "add-customer";
    }

    @PostMapping("/save")
    public String saveCustomer(@Valid @ModelAttribute Customer customer,
                               BindingResult result, Model model) {
        if (result.hasErrors()) {
            return "add-customer";
        }
        service.saveCustomer(customer);
        return "redirect:/customers/list";
    }

    @GetMapping("/edit/{id}")
    public String editCustomer(@PathVariable Long id, Model model) {
        model.addAttribute("customer", service.getCustomerById(id));
        return "add-customer";
    }

    @GetMapping("/delete/{id}")
    public String deleteCustomer(@PathVariable Long id) {
        service.deleteCustomer(id);
        return "redirect:/customers/list";
    }
}
