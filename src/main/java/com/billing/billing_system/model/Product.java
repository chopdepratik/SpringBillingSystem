package com.billing.billing_system.model;

import java.util.UUID;

public class Product {

    private String id;
    private String name;
    private Double price;
    private Float gstPercentage;
    private Integer stockQuantity;

    public Product( String name, Double price, Float gstPercentage, Integer stockQuantity) {
        this.id = UUID.randomUUID().toString();
        this.name = name;
        this.price = price;
        this.gstPercentage = gstPercentage;
        this.stockQuantity = stockQuantity;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public Float getGstPercentage() {
        return gstPercentage;
    }

    public void setGstPercentage(Float gstPercentage) {
        this.gstPercentage = gstPercentage;
    }

    public Integer getStockQuantity() {
        return stockQuantity;
    }

    public void setStockQuantity(Integer stockQuantity) {
        this.stockQuantity = stockQuantity;
    }

    @Override
    public String toString() {
        return "Product{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", price=" + price +
                ", gstPercentage=" + gstPercentage +
                ", stockQuantity=" + stockQuantity +
                '}';
    }

}
