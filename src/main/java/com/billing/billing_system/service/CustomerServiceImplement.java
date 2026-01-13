package com.billing.billing_system.service;

import com.billing.billing_system.model.Customer;
import com.billing.billing_system.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerServiceImplement implements CustomerServiceInterface {

    private CustomerRepository customerRepository;

    public CustomerServiceImplement(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Override
    public boolean addCustomer(Customer customer) {

        if (customer.getName() == null || customer.getEmail() == null) {
            throw new RuntimeException("Invalid customer data");
        }

        if (customer.getName().length() < 1 || customer.getEmail().length() <= 4) {
            throw new RuntimeException("Invalid customer details");
        }

        customerRepository.addCustomer(customer);
        return true;
    }

    @Override
    public Customer updateById(String id, Customer customer) {
        Customer updated = customerRepository.updateById(id, customer);

        if (updated == null) {
            throw new RuntimeException("Customer not found");
        }

        return updated;
    }

    @Override
    public List<Customer> getAllCustomer() {
        return customerRepository.getAllCustomer();
    }

    @Override
    public boolean deleteById(String id) {
        boolean deleted = customerRepository.deleteById(id);

        if (!deleted) {
            throw new RuntimeException("Customer not found");
        }

        return true;
    }
}
