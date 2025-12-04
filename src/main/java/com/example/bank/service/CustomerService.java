package com.example.bank.service;

import com.example.bank.entity.Customer;

import java.util.List;
import java.util.UUID;

public interface CustomerService {
    Customer createCustomer(Customer customer);

    Customer getCustomer(UUID customerId);

    List<Customer> getAllCustomers();
}
