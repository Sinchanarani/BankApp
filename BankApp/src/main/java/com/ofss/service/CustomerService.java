package com.ofss.service;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import com.ofss.model.Customer;
import com.ofss.model.CustomerRepository;
@Service
public class CustomerService {
    @Autowired
    private CustomerRepository customerRepository;
    // API 1 GET all customers
    public List<Customer> listCustomers() {
        List<Customer> allCustomers = new ArrayList<>();
        customerRepository.findAll().forEach(allCustomers::add);
        return allCustomers;
    }
 //API 2 Get customer by ID
    public Customer getCustomerById(int customerId) {
        return customerRepository.findById(customerId)
                .orElseThrow(() -> new RuntimeException("Customer with ID " + customerId + " not found"));
    }
 //API 3 Save a new customer
    public Customer addCustomer(Customer customer) {
        return customerRepository.save(customer); // returns the saved Customer object
    }
    public ResponseEntity<String> updateCustomer(int customerId, Customer updatedCustomer) {
        Optional<Customer> optional = customerRepository.findById(customerId);
        if (optional.isPresent()) {
            Customer existingCustomer = optional.get();
            existingCustomer.setFirstName(updatedCustomer.getFirstName());
            existingCustomer.setLastName(updatedCustomer.getLastName());
            existingCustomer.setEmailId(updatedCustomer.getEmailId());
            existingCustomer.setPhoneNumber(updatedCustomer.getPhoneNumber());
            customerRepository.save(existingCustomer);
            return ResponseEntity.status(HttpStatus.OK).body("Customer updated successfully!");
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Customer with ID " + customerId + " not found");
        }
    }
    //API 5 Partial update (PATCH)
    public ResponseEntity<String> patchCustomer(int customerId, Customer updatedFields) {
        Optional<Customer> optional = customerRepository.findById(customerId);
        if (optional.isPresent()) {
            Customer existingCustomer = optional.get();
            if (updatedFields.getFirstName() != null)
                existingCustomer.setFirstName(updatedFields.getFirstName());
            if (updatedFields.getLastName() != null)
                existingCustomer.setLastName(updatedFields.getLastName());
            if (updatedFields.getEmailId() != null)
                existingCustomer.setEmailId(updatedFields.getEmailId());
            if (updatedFields.getPhoneNumber() != null)
                existingCustomer.setPhoneNumber(updatedFields.getPhoneNumber());
            customerRepository.save(existingCustomer);
            return ResponseEntity.status(HttpStatus.OK).body("Customer patched successfully!");
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Customer with ID " + customerId + " not found");
        }
    }
}