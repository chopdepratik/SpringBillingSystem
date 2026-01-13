package com.billing.billing_system.controller;



import com.billing.billing_system.dto.InvoiceRequestDTO;
import com.billing.billing_system.model.Invoice;
import com.billing.billing_system.service.InvoiceServiceImplement;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/invoice")
public class InvoiceController {

    private InvoiceServiceImplement invoiceService;

    public InvoiceController(InvoiceServiceImplement invoiceService) {
        this.invoiceService = invoiceService;
    }

    // Generate Bill
    @PostMapping("/generate")
    public Invoice generateInvoice(@RequestBody InvoiceRequestDTO dto) {
        return invoiceService.generateInvoice(dto);
    }

    // Get all invoices
    @GetMapping("/all")
    public List<Invoice> getAllInvoices() {
        return invoiceService.getAllInvoices();
    }

    // Get invoice by ID
    @GetMapping("/{id}")
    public Invoice getInvoiceById(@PathVariable String id) {
        return invoiceService.getInvoiceById(id);
    }

    // Get invoices of a customer
    @GetMapping("/customer/{customerId}")
    public List<Invoice> getInvoiceByCustomer(@PathVariable String customerId) {
        return invoiceService.getInvoiceByCustomerId(customerId);
    }
}

