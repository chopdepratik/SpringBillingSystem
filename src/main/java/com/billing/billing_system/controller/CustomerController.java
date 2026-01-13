package com.billing.billing_system.controller;

import com.billing.billing_system.model.Customer;

import com.billing.billing_system.service.CustomerServiceImplement;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customer")
public class CustomerController {
    private CustomerServiceImplement customerServiceImplement;
    public CustomerController(CustomerServiceImplement customerServiceImplement){
        this.customerServiceImplement=customerServiceImplement;
    }

    @PostMapping("/add")
    public boolean addCustomer(@RequestBody Customer customer){
        try{
            return  customerServiceImplement.addCustomer(customer);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @GetMapping("/get-all-customer")
    public List<Customer> getAllCustomer(){
        try{
            return  customerServiceImplement.getAllCustomer();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @PutMapping("/update-by-id/{id}")
    public Customer updateById(@PathVariable String id, @RequestBody Customer customer){

        try{
            return  customerServiceImplement.updateById(id,customer);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @DeleteMapping("/delete-by-id/{id}")
    public boolean deleteById(@PathVariable String id){

        try{
            return  customerServiceImplement.deleteById(id);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
