package com.customerservice.www.service;

import com.customerservice.www.model.Customer;
import com.customerservice.www.repo.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Service
public class CustomerService {
    @Autowired
    CustomerRepository customerRepository;

    public Customer addCustomer(Customer customer){
        return customerRepository.save(customer);
    }

    public List<Customer> getAllCustomers(){
        return customerRepository.findAll();
    }

    public Customer getCustomerById(int custId){
        return customerRepository.findById(custId).orElseThrow(() -> new RuntimeException("Customer not found with ID: " + custId));
    }

    public Customer updateCustomer(Customer customer){
        Customer cust=customerRepository.findById(customer.getCustId()).orElseThrow(() -> new RuntimeException("Customer not found with id: " + customer.getCustId()));
        cust.setCustName(customer.getCustName());
        cust.setCustAdd(customer.getCustAdd());

        return customerRepository.save(cust);
    }

    public String deleteCustomer(int custId){
        Customer cust=customerRepository.findById((custId)).orElseThrow(()-> new RuntimeException("Customer not found with id: " + custId));
        customerRepository.delete(cust);
        return "Record Successfully Deleted";
    }
}
