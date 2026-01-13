package com.billing.billing_system.service;

import com.billing.billing_system.dto.InvoiceRequestDTO;
import com.billing.billing_system.model.*;
import com.billing.billing_system.repository.CustomerRepository;
import com.billing.billing_system.repository.InvoiceItemRepository;
import com.billing.billing_system.repository.InvoiceRepository;
import com.billing.billing_system.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Service
public class InvoiceServiceImplement implements InvoiceService {

    private final InvoiceRepository invoiceRepository;
    private final ProductRepository productRepository;
    private final CustomerRepository customerRepository;
    private final InvoiceItemRepository invoiceItemRepository;

    public InvoiceServiceImplement(InvoiceRepository invoiceRepository,
                                   ProductRepository productRepository,
                                   CustomerRepository customerRepository,
                                   InvoiceItemRepository invoiceItemRepository) {
        this.invoiceRepository = invoiceRepository;
        this.productRepository = productRepository;
        this.customerRepository = customerRepository;
        this.invoiceItemRepository = invoiceItemRepository;
    }

    @Override
    public Invoice generateInvoice(InvoiceRequestDTO dto) {

        Customer customer = customerRepository.getCustomerById(dto.getCustomerId());
        if (customer == null) {
            throw new RuntimeException("Customer not found");
        }

        Invoice invoice = new Invoice(
                new Date(),
                customer,
                new ArrayList<>(),
                0,
                0,
                dto.getDiscount(),
                0
        );

        invoiceRepository.saveInvoice(invoice);

        double totalAmount = 0;
        double totalTax = 0;
        List<InvoiceItem> invoiceItems = new ArrayList<>();

        for (InvoiceRequestDTO.ItemDTO item : dto.getItems()) {

            Product product = productRepository.getProductById(item.getProductId());

            double price = product.getPrice() * item.getQuantity();
            double tax = price * (product.getGstPercentage() / 100);
            double total = price + tax;

            totalAmount += price;
            totalTax += tax;

            InvoiceItem invoiceItem = new InvoiceItem(
                    invoice.getInvoiceId(),
                    product,
                    item.getQuantity(),
                    price,
                    (float) tax,
                    total
            );

            invoiceItems.add(invoiceItem);
            invoiceItemRepository.save(invoiceItem);

            product.setStockQuantity(product.getStockQuantity() - item.getQuantity());
            productRepository.updateById(product.getId(), product);
        }

        double discountAmount = totalAmount * (dto.getDiscount() / 100);
        double finalAmount = totalAmount + totalTax - discountAmount;

        invoice.setTotalAmount(totalAmount);
        invoice.setTotalTax(totalTax);
        invoice.setFinalAmount(finalAmount);
        invoice.setItems(invoiceItems);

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
