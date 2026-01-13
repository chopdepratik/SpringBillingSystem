package com.billing.billing_system.model;

import java.util.Date;
import java.util.List;
import java.util.UUID;

public class Invoice {

    private String invoiceId;
    private Date invoiceDate;
    private Customer customer;
    private List<InvoiceItem> items;
    private double totalAmount;
    private double totalTax;
    private float discount;
    private double finalAmount;

    public Invoice(Date invoiceDate, Customer customer,
                   List<InvoiceItem> items,
                   double totalAmount, double totalTax,
                   float discount, double finalAmount) {

        this.invoiceId = UUID.randomUUID().toString();
        this.invoiceDate = invoiceDate;
        this.customer = customer;
        this.items = items;
        this.totalAmount = totalAmount;
        this.totalTax = totalTax;
        this.discount = discount;
        this.finalAmount = finalAmount;
    }

    public String getInvoiceId() {
        return invoiceId;
    }

    public Date getInvoiceDate() {
        return invoiceDate;
    }

    public Customer getCustomer() {
        return customer;
    }

    public List<InvoiceItem> getItems() {
        return items;
    }

    public void setItems(List<InvoiceItem> items) {
        this.items = items;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public double getTotalTax() {
        return totalTax;
    }

    public void setTotalTax(double totalTax) {
        this.totalTax = totalTax;
    }

    public float getDiscount() {
        return discount;
    }

    public double getFinalAmount() {
        return finalAmount;
    }

    public void setFinalAmount(double finalAmount) {
        this.finalAmount = finalAmount;
    }
}
