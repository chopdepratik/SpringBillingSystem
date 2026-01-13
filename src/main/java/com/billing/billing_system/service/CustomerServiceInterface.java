package com.billing.billing_system.service;

import com.billing.billing_system.model.Customer;
import com.billing.billing_system.model.Product;

import java.util.List;

public interface CustomerServiceInterface {
    abstract boolean addCustomer(Customer customer);
    abstract Customer updateById(String id, Customer customer);
    abstract List<Customer> getAllCustomer();
    abstract  boolean deleteById(String id);
}
