package com.example.demo2.service;

import com.example.demo2.model.Medicine;
import com.example.demo2.model.Sale;
import com.example.demo2.model.SaleItem;
import com.example.demo2.repository.MedicineRepository;
import com.example.demo2.repository.SaleRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SaleService {

    @Autowired
    private SaleRepository saleRepository;

    @Autowired
    private MedicineRepository medicineRepository;

    @Transactional
    public Sale saveSale(Sale sale) {
        // Reduce medicine stock and calculate price for each item
        for (SaleItem item : sale.getItems()) {
            Medicine med = item.getMedicine();
            int qty = item.getQuantity();

            // Reduce stock
            if (med.getQuantity() < qty) {
                throw new IllegalArgumentException("Not enough stock for medicine: " + med.getName());
            }
            med.setQuantity(med.getQuantity() - qty);
            medicineRepository.save(med);

            // Set item total price
            item.setPrice(med.getPrice() * qty);
            item.setSale(sale); // link back
        }

        // Calculate total amount
        double total = sale.getItems().stream()
                .mapToDouble(SaleItem::getPrice).sum();
        sale.setTotalAmount(total);

        return saleRepository.save(sale);
    }

    public List<Sale> getAllSales() {
        return saleRepository.findAll();
    }

    public Sale getSaleById(Long id) {
        return saleRepository.findById(id).orElse(null);
    }
}
