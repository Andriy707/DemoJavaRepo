package com.example.demo.service;

import com.example.demo.model.Customer;
import com.example.demo.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * Service layer for Customer management.
 */
@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final KafkaTemplate<String, String> kafkaTemplate;

    @Value("${kafka.topics.customer-events}")
    private String customerEventsTopic;

    public Customer createCustomer(Customer customer) {
        log.info("Creating customer: {} {}", customer.getFirstName(), customer.getLastName());
        
        if (customerRepository.existsByEmail(customer.getEmail())) {
            throw new IllegalArgumentException("Customer with this email already exists");
        }

        Customer savedCustomer = customerRepository.save(customer);
        
        // Publish customer creation event to Kafka
        String message = String.format("CUSTOMER_CREATED: ID=%d, Email=%s", 
                                      savedCustomer.getId(), savedCustomer.getEmail());
        kafkaTemplate.send(customerEventsTopic, message);
        
        log.info("Customer created with ID: {}", savedCustomer.getId());
        return savedCustomer;
    }

    @Transactional(readOnly = true)
    public Optional<Customer> getCustomerById(Long id) {
        return customerRepository.findById(id);
    }

    @Transactional(readOnly = true)
    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<Customer> getCustomerByEmail(String email) {
        return customerRepository.findByEmail(email);
    }

    public Customer updateCustomer(Long id, Customer customerDetails) {
        log.info("Updating customer with ID: {}", id);
        
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Customer not found with ID: " + id));

        customer.setFirstName(customerDetails.getFirstName());
        customer.setLastName(customerDetails.getLastName());
        customer.setEmail(customerDetails.getEmail());
        customer.setPhoneNumber(customerDetails.getPhoneNumber());
        customer.setAddress(customerDetails.getAddress());
        customer.setCity(customerDetails.getCity());
        customer.setCountry(customerDetails.getCountry());
        customer.setPassportNumber(customerDetails.getPassportNumber());
        customer.setDateOfBirth(customerDetails.getDateOfBirth());

        Customer updatedCustomer = customerRepository.save(customer);
        
        // Publish customer update event to Kafka
        String message = String.format("CUSTOMER_UPDATED: ID=%d, Email=%s", 
                                      updatedCustomer.getId(), updatedCustomer.getEmail());
        kafkaTemplate.send(customerEventsTopic, message);
        
        return updatedCustomer;
    }

    public void deleteCustomer(Long id) {
        log.info("Deleting customer with ID: {}", id);
        
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Customer not found with ID: " + id));

        customerRepository.delete(customer);
        
        log.info("Customer deleted with ID: {}", id);
    }
}

