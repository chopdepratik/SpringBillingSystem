package com.billing.billing_system.model;

import java.util.UUID;

public class InvoiceItem {

    private String id;
    private Invoice invoice;   // 👈 ADD THIS
    private Product product;
    private int quantity;
    private double price;
    private float taxAmount;
    private double total;

    public InvoiceItem(Invoice invoice, Product product, int quantity,
                       double price, float taxAmount, double total) {

        this.id = UUID.randomUUID().toString();
        this.invoice = invoice;
        this.product = product;
        this.quantity = quantity;
        this.price = price;
        this.taxAmount = taxAmount;
        this.total = total;
    }

    public Invoice getInvoice() {
        return invoice;
    }

    public void setInvoice(Invoice invoice) {
        this.invoice = invoice;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public float getTaxAmount() {
        return taxAmount;
    }

    public void setTaxAmount(float taxAmount) {
        this.taxAmount = taxAmount;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    @Override
    public String toString() {
        return "InvoiceItem{" +
                "id='" + id + '\'' +
                ", product=" + product +
                ", quantity=" + quantity +
                ", price=" + price +
                ", taxAmount=" + taxAmount +
                ", total=" + total +
                '}';
    }
}
