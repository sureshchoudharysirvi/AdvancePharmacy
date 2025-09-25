package com.example.demo2.controller;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.example.demo2.model.Sale;
import com.example.demo2.model.SaleItem;
import com.example.demo2.service.CustomerService;
import com.example.demo2.service.DoctorService;
import com.example.demo2.service.MedicineService;
import com.example.demo2.service.SaleService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/sales")
public class SaleController {

    @Autowired
    private SaleService saleService;

    @Autowired
    private MedicineService medicineService;

    @Autowired
    private CustomerService customerService;

    @Autowired
    private DoctorService doctorService;

    // ✅ Show Sale Form
    @GetMapping("/add")
    public String showSaleForm(Model model) {
        model.addAttribute("sale", new Sale());
        model.addAttribute("customers", customerService.getAllCustomers());
        model.addAttribute("medicines", medicineService.getAllMedicines());
        model.addAttribute("doctors", doctorService.getAllDoctors()); // ✅ Include doctor list
        return "add-sale";
    }

    // ✅ Save Sale
    @PostMapping("/save")
    public String saveSale(@ModelAttribute Sale sale,
                           @RequestParam("medicineId") List<Long> medicineIds,
                           @RequestParam("quantities") List<Integer> quantities,
                           @RequestParam("customerId") Long customerId,
                           @RequestParam("doctorId") Long doctorId) { // ✅ Receive doctorId

        List<SaleItem> items = new ArrayList<>();
        for (int i = 0; i < medicineIds.size(); i++) {
            SaleItem item = new SaleItem();
            item.setMedicine(medicineService.getMedicineById(medicineIds.get(i)));
            item.setQuantity(quantities.get(i));
            items.add(item);
        }

        sale.setItems(items);
        sale.setCustomer(customerService.getCustomerById(customerId));
        sale.setDoctor(doctorService.getDoctorById(doctorId)); // ✅ Set doctor in sale
        sale.setDate(LocalDate.now());

        saleService.saveSale(sale);
        return "redirect:/sales/invoice/" + sale.getId();
    }

    // ✅ View Invoice
    @GetMapping("/invoice/{id}")
    public String showInvoice(@PathVariable Long id, Model model) {
        Sale sale = saleService.getSaleById(id);
        model.addAttribute("sale", sale);
        return "invoice";
    }

    // ✅ View All Sales
    @GetMapping("/list")
    public String viewAllSales(Model model) {
        model.addAttribute("sales", saleService.getAllSales());
        return "list-sales";
    }
}
