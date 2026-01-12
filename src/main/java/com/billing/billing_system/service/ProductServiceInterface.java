package com.billing.billing_system.service;

import com.billing.billing_system.model.Product;

import java.util.List;

public interface ProductServiceInterface {
    abstract boolean addProduct(Product product);
    abstract Product updateById(String id, Product product);
    abstract List<Product> getAllProduct();
    abstract Product addProduct(String id);
    abstract  boolean deleteProduct(String id);

}
