package com.customerservice.www.controller;

import com.customerservice.www.model.Customer;
import com.customerservice.www.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customer")
public class CustomerController {
    @Autowired
    CustomerService customerService;

    @PostMapping("/add")
    public Customer addCustomer(@RequestBody Customer customer){
        return customerService.addCustomer(customer);
    }

    @GetMapping("/fetch")
    public List<Customer> getAllCustomers(){
        return customerService.getAllCustomers();
    }

    @GetMapping("/fetch/{custId}")
    public Customer getCustomerById(@PathVariable int custId){
        return customerService.getCustomerById(custId);
    }

    @PutMapping("/update")
    public Customer updateCustomer(@RequestBody Customer customer){
        return customerService.updateCustomer(customer);
    }

    @DeleteMapping("/delete/{custId}")
    public String deleteCustomer(@PathVariable int custId){
        return customerService.deleteCustomer(custId);
    }
}
