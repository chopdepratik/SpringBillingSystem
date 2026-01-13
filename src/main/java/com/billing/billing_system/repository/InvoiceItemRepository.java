package com.billing.billing_system.repository;

import com.billing.billing_system.model.InvoiceItem;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class InvoiceItemRepository {

    private final List<InvoiceItem> invoiceItems = new ArrayList<>();

    public void save(InvoiceItem item){
        invoiceItems.add(item);
    }

    public List<InvoiceItem> getByInvoiceId(String invoiceId){
        List<InvoiceItem> list = new ArrayList<>();
        for(InvoiceItem i : invoiceItems){
            if(i.getInvoiceId().equals(invoiceId)){   // ✅ correct
                list.add(i);
            }
        }
        return list;
    }
}
