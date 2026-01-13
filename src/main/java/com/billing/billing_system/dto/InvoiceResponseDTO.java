package com.billing.billing_system.dto;

import java.util.Date;
import java.util.List;

public class InvoiceResponseDTO {

    private String invoiceId;
    private Date invoiceDate;
    private String customerName;
    private double totalAmount;
    private double totalTax;
    private float discount;
    private double finalAmount;
    private List<ItemResponseDTO> items;

    public static class ItemResponseDTO {
        private String productName;
        private int quantity;
        private double price;
        private float tax;
        private double total;

        public String getProductName() { return productName; }
        public void setProductName(String productName) { this.productName = productName; }

        public int getQuantity() { return quantity; }
        public void setQuantity(int quantity) { this.quantity = quantity; }

        public double getPrice() { return price; }
        public void setPrice(double price) { this.price = price; }

        public float getTax() { return tax; }
        public void setTax(float tax) { this.tax = tax; }

        public double getTotal() { return total; }
        public void setTotal(double total) { this.total = total; }
    }

    // getters and setters omitted for brevity
}

