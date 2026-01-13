package com.billing.billing_system.service;

import com.billing.billing_system.dto.InvoiceRequestDTO;
import com.billing.billing_system.model.*;
import com.billing.billing_system.repository.CustomerRepository;
import com.billing.billing_system.repository.InvoiceRepository;
import com.billing.billing_system.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Service
public class InvoiceServiceImplement implements InvoiceService {

    private InvoiceRepository invoiceRepository;
    private ProductRepository productRepository;
    private CustomerRepository customerRepository;

    public InvoiceServiceImplement(InvoiceRepository invoiceRepository,
                                   ProductRepository productRepository,
                                   CustomerRepository customerRepository) {
        this.invoiceRepository = invoiceRepository;
        this.productRepository = productRepository;
        this.customerRepository = customerRepository;
    }

    @Override
    public Invoice generateInvoice(InvoiceRequestDTO dto) {

        // 1️⃣ Validate Customer
        Customer customer = customerRepository.getCustomerById(dto.getCustomerId());
        if (customer == null) {
            throw new RuntimeException("Customer not found");
        }

        // 2️⃣ Create invoice first with temporary totals
        Invoice invoice = new Invoice(
                new Date(),
                customer,
                new ArrayList<>(),  // empty items
                0,
                0,
                dto.getDiscount(),
                0
        );

        double totalAmount = 0;
        double totalTax = 0;

        List<InvoiceItem> invoiceItems = new ArrayList<>();

        // 3️⃣ Process each product
        for (InvoiceRequestDTO.ItemDTO item : dto.getItems()) {

            Product product = productRepository.getProductById(item.getProductId());
            if (product == null) {
                throw new RuntimeException("Product not found: " + item.getProductId());
            }

            if (product.getStockQuantity() < item.getQuantity()) {
                throw new RuntimeException("Insufficient stock for " + product.getName());
            }

            double price = product.getPrice() * item.getQuantity();
            double tax = price * (product.getGstPercentage() / 100);
            double total = price + tax;

            totalAmount += price;
            totalTax += tax;

            // 4️⃣ Create InvoiceItem and link to Invoice
            InvoiceItem invoiceItem = new InvoiceItem(
                    invoice,               // link to invoice
                    product,
                    item.getQuantity(),
                    price,
                    (float) tax,
                    total
            );

            invoiceItems.add(invoiceItem);

            // 5️⃣ Reduce stock
            product.setStockQuantity(product.getStockQuantity() - item.getQuantity());
        }

        // 6️⃣ Calculate final amount after discount
        double discountAmount = totalAmount * (dto.getDiscount() / 100);
        double finalAmount = totalAmount + totalTax - discountAmount;

        // 7️⃣ Update invoice totals and items
        invoice.setTotalAmount(totalAmount);
        invoice.setTotalTax(totalTax);
        invoice.setFinalAmount(finalAmount);
        invoice.setItems(invoiceItems);

        // 8️⃣ Save invoice
        invoiceRepository.saveInvoice(invoice);

        return invoice;
    }

    @Override
    public List<Invoice> getAllInvoices() {
        return invoiceRepository.getAllInvoices();
    }

    @Override
    public Invoice getInvoiceById(String id) {
        return invoiceRepository.getById(id);
    }

    @Override
    public List<Invoice> getInvoiceByCustomerId(String customerId) {
        return invoiceRepository.getByCustomerId(customerId);
    }
}
