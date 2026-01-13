package com.billing.billing_system.repository;

import com.billing.billing_system.model.Customer;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class CustomerRepository {
    public List<Customer> customerData = new ArrayList<>() ;

    public void addCustomer(Customer customer){

        Customer c = new Customer(customer.getName(),customer.getPhone(),customer.getEmail(),customer.getAddress());
        customerData.add(c);

    }

    public List<Customer> getAllCustomer(){
        return customerData;
    }

    public Customer updateById(String id, Customer customer){
        for(int i=0;i<customerData.size();i++){
            if(customerData.get(i).getId().equals(id)){
                Customer c = customerData.get(i);
                c.setName(customer.getName());
                c.setEmail(customer.getEmail());
                customerData.set(i,c);
                return  c;
            }
        }
        return null;
    }

    public boolean deleteById(String id){
        for(int i=0;i<customerData.size();i++){
            if(customerData.get(i).getId().equals(id)){
                customerData.remove(i);
                return  true;
            }
        }
        return false;
    }

    public Customer getCustomerById(String id){
        for(int i=0;i<customerData.size();i++){
            if(customerData.get(i).getId().equals(id)){

                return  customerData.get((i));
            }
        }
        return null;
    }


}
