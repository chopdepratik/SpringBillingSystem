package com.billing.billing_system.repository;

import com.billing.billing_system.model.Invoice;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class InvoiceRepository {

    private List<Invoice> invoiceData = new ArrayList<>();

    public Invoice saveInvoice(Invoice invoice){
        invoiceData.add(invoice);
        return invoice;
    }

    public List<Invoice> getAllInvoices(){
        return invoiceData;
    }

    public Invoice getById(String id){
        for(Invoice i : invoiceData){
            if(i.getInvoiceId().equals(id)){
                return i;
            }
        }
        return null;
    }

    public List<Invoice> getByCustomerId(String customerId){
        List<Invoice> result = new ArrayList<>();
        for(Invoice i : invoiceData){
            if(i.getCustomer().getId().equals(customerId)){
                result.add(i);
            }
        }
        return result;
    }
}
