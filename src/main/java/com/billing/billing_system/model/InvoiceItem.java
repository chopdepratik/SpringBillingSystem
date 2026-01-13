package com.billing.billing_system.model;

public class InvoiceItem {

    private String invoiceId;      // FK
    private Product product;
    private int quantity;
    private double price;
    private float tax;
    private double total;

    public InvoiceItem() {}

    public InvoiceItem(String invoiceId, Product product,
                       int quantity, double price, float tax, double total) {
        this.invoiceId = invoiceId;
        this.product = product;
        this.quantity = quantity;
        this.price = price;
        this.tax = tax;
        this.total = total;
    }

    public String getInvoiceId() {
        return invoiceId;
    }
    public void setInvoiceId(String invoiceId) {
        this.invoiceId = invoiceId;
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

    public float getTax() {
        return tax;
    }
    public void setTax(float tax) {
        this.tax = tax;
    }

    public double getTotal() {
        return total;
    }
    public void setTotal(double total) {
        this.total = total;
    }
}
