package com.billing.billing_system.service;

import com.billing.billing_system.model.Invoice;
import com.billing.billing_system.dto.InvoiceRequestDTO;

import java.util.List;

public interface InvoiceService {

    Invoice generateInvoice(InvoiceRequestDTO requestDTO);

    List<Invoice> getAllInvoices();

    Invoice getInvoiceById(String id);

    List<Invoice> getInvoiceByCustomerId(String customerId);
}

