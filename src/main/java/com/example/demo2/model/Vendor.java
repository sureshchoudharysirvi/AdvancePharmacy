package com.example.demo2.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class Vendor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String contact;
    private String address;     
    private String billNumber;
    private LocalDate billDate;

    
    public Vendor() {}

   
    public Vendor(String name, String contact, String address, String billNumber, LocalDate billDate) {
        this.name = name;
        this.contact = contact;
        this.address = address;
        this.billNumber = billNumber;
        this.billDate = billDate;
    }

    
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public String getAddress() {        
        return address;
    }

    public void setAddress(String address) {  
        this.address = address;
    }

    public String getBillNumber() {
        return billNumber;
    }

    public void setBillNumber(String billNumber) {
        this.billNumber = billNumber;
    }

    public LocalDate getBillDate() {
        return billDate;
    }

    public void setBillDate(LocalDate billDate) {
        this.billDate = billDate;
    }
}
