package com.example.demo2.controller;

import com.example.demo2.service.CustomerService;
import com.example.demo2.service.MedicineService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @Autowired
    private MedicineService medicineService;

    @Autowired
    private CustomerService customerService;

    @GetMapping("/home")
    public String home(Model model, HttpSession session) {
        // ✅ Session check
        if (session.getAttribute("loggedIn") == null) {
            return "redirect:/login";  // ⛔ Not logged in → go to login page
        }

        // ✅ If logged in, load dashboard data
        model.addAttribute("totalMedicines", medicineService.getAllMedicines().size());
        model.addAttribute("totalCustomers", customerService.getAllCustomers().size());
        model.addAttribute("lowStock", medicineService.getAllMedicines()
                .stream().filter(m -> m.getQuantity() < 5).toList());

        return "home";  // Renders home.html (dashboard)
    }
}
