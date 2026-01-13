package com.billing.billing_system.repository;

import com.billing.billing_system.model.InvoiceItem;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public class InvoiceItemRepository {

    private List<InvoiceItem> invoiceItems = new ArrayList<>();

    public void save(InvoiceItem item){
        invoiceItems.add(item);
    }

    public List<InvoiceItem> getByInvoiceId(String invoiceId){
        List<InvoiceItem> list = new ArrayList<>();
        for(InvoiceItem i : invoiceItems){
            if(i.getInvoice().getInvoiceId().equals(invoiceId)){
                list.add(i);
            }
        }
        return list;
    }
}

