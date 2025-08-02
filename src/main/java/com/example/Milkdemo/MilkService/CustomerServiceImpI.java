package com.example.Milkdemo.MilkService;

import com.example.Milkdemo.MilkModel.Customer;
import com.example.Milkdemo.MilkRepository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class CustomerServiceImpI implements CustomerServiceInterface {

    @Autowired
    public CustomerRepository customerRepository;

    @Override
    public Customer saveCustomer(Customer customer) {

        // Validate customer name
        if (customer.getCustomerName() == null || customer.getCustomerName().trim().isEmpty()) {
            throw new IllegalArgumentException("Customer name is required.");
        }

        // Validate mobile number
        if (customer.getCustomerMobileNo() == null || !customer.getCustomerMobileNo().matches("\\d{10}")) {
            throw new IllegalArgumentException("Mobile number must be exactly 10 digits.");
        }

        // Validate address
        if (customer.getCustomerAddress() == null || customer.getCustomerAddress().trim().isEmpty()) {
            throw new IllegalArgumentException("Customer address is required.");
        }

        // Validate date (should not be in the future)
        if (customer.getDate() != null && customer.getDate().isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Date cannot be in the future.");
        }

        // Validate milk demand
        if (customer.getMilkDemand() == null) {
            throw new IllegalArgumentException("Milk demand is required.");
        } else if (customer.getMilkDemand() < 0) {
            throw new IllegalArgumentException("Milk demand must be 0 or a positive number.");
        }

        // Validate today's outstanding
        if (customer.getTodaysOutstanding() == null) {
            throw new IllegalArgumentException("Today's outstanding is required.");
        } else if (customer.getTodaysOutstanding() < 0) {
            throw new IllegalArgumentException("Today's outstanding must be 0 or a positive number.");
        }

        // Validate overall outstanding
        if (customer.getOverallOutstanding() == null) {
            throw new IllegalArgumentException("Overall outstanding is required.");
        } else if (customer.getOverallOutstanding() < 0) {
            throw new IllegalArgumentException("Overall outstanding must be 0 or a positive number.");
        }

        return customerRepository.save(customer);
    }

    @Override
    public Customer getCustomerById(int customerId) {
        return customerRepository.findById(customerId).orElse(null);
    }

    @Override
    public boolean deleteCustomerById(int customerId) {
        if (customerRepository.existsById(customerId)) {
            customerRepository.deleteById(customerId);
            return true;
        } else {
            return false;
        }
    }

    @Override
    public Customer updateCustomer(int customerId, Customer updatedCustomer) {
        Customer existingCustomer = customerRepository.findById(customerId).orElse(null);
        if (existingCustomer != null) {
            existingCustomer.setCustomerName(updatedCustomer.getCustomerName());
            existingCustomer.setCustomerMobileNo(updatedCustomer.getCustomerMobileNo());
            existingCustomer.setCustomerAddress(updatedCustomer.getCustomerAddress());
            existingCustomer.setCustomerLocation(updatedCustomer.getCustomerLocation());
            existingCustomer.setDate(updatedCustomer.getDate());
            existingCustomer.setMilkDemand(updatedCustomer.getMilkDemand());
            existingCustomer.setTodaysOutstanding(updatedCustomer.getTodaysOutstanding());
            existingCustomer.setOverallOutstanding(updatedCustomer.getOverallOutstanding());

            return customerRepository.save(existingCustomer);
        } else {
            return null;
        }
    }
}
