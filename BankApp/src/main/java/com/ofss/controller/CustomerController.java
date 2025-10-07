package com.ofss.controller;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import com.ofss.model.Customer;
import com.ofss.service.CustomerService;
@RestController
public class CustomerController {
    @Autowired
    private CustomerService customerService;
    
    //1 List all customers(GET)
    @GetMapping("/customers")
    public List<Customer> listAllCustomers() {
        return customerService.listCustomers();
    }
 // 2 Get customer by ID(GET)
    @GetMapping("/customers/id/{customerId}")
    public ResponseEntity<Customer> getCustomerById(@PathVariable int customerId) {
        Customer customer = customerService.getCustomerById(customerId);
        return ResponseEntity.ok(customer);
    }
 // 3 Add a new customer(POST)
    @PostMapping("/customers")
    public ResponseEntity<String> addCustomer(@RequestBody Customer customer) {
        customerService.addCustomer(customer);
        return ResponseEntity.ok("Customer added successfully!");
    }
 // 4 complete update(PUT)
    @PutMapping("/customers/id/{customerId}")
    public ResponseEntity<String> updateCustomer(@PathVariable int customerId, @RequestBody Customer customer) {
        return customerService.updateCustomer(customerId, customer);
    }
// 5  partial update(PATCH)
    @PatchMapping("/customers/id/{customerId}")
    public ResponseEntity<String> patchCustomer(@PathVariable int customerId, @RequestBody Customer customer) {
        return customerService.patchCustomer(customerId, customer);
    }
}