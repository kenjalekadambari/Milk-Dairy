package com.example.Milkdemo.Service;

import com.example.Milkdemo.MilkModel.Customer;
import com.example.Milkdemo.MilkRepository.CustomerRepository;
import com.example.Milkdemo.MilkService.CustomerServiceImpI;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class CustomerServiceImplTest {

    @InjectMocks
    private CustomerServiceImpI customerService;

    @Mock
    private CustomerRepository customerRepository;

    private Customer customer;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        customer = new Customer();
        customer.setCustomerId(1);
        customer.setCustomerName("Vishal");
        customer.setCustomerMobileNo("9876543210");
        customer.setCustomerAddress("Pune");
        customer.setCustomerLocation("Wakad");
        customer.setDate(LocalDate.now());
        customer.setMilkDemand(5.0);
        customer.setTodaysOutstanding(100.0);
        customer.setOverallOutstanding(500.0);
    }

    @Test
    void testSaveCustomer_Success() {
        when(customerRepository.save(customer)).thenReturn(customer);

        Customer saved = customerService.saveCustomer(customer);
        assertNotNull(saved);
        assertEquals("Vishal", saved.getCustomerName());
    }

    @Test
    void testSaveCustomer_InvalidName() {
        customer.setCustomerName("");
        Exception exception = assertThrows(IllegalArgumentException.class,
                () -> customerService.saveCustomer(customer));
        assertEquals("Customer name is required.", exception.getMessage());
    }

    @Test
    void testGetCustomerById_Found() {
        when(customerRepository.findById(1)).thenReturn(Optional.of(customer));

        Customer result = customerService.getCustomerById(1);
        assertNotNull(result);
        assertEquals(1, result.getCustomerId());
    }

    @Test
    void testGetCustomerById_NotFound() {
        when(customerRepository.findById(2)).thenReturn(Optional.empty());

        Customer result = customerService.getCustomerById(2);
        assertNull(result);
    }

    @Test
    void testDeleteCustomerById_Success() {
        when(customerRepository.existsById(1)).thenReturn(true);

        boolean result = customerService.deleteCustomerById(1);
        assertTrue(result);
        verify(customerRepository).deleteById(1);
    }

    @Test
    void testDeleteCustomerById_NotFound() {
        when(customerRepository.existsById(99)).thenReturn(false);

        boolean result = customerService.deleteCustomerById(99);
        assertFalse(result);
        verify(customerRepository, never()).deleteById(anyInt());
    }

    @Test
    void testUpdateCustomer_Success() {
        Customer updatedCustomer = new Customer(1, "Updated", "9123456789", "Mumbai", "Andheri",
                LocalDate.now(), 6.0, 200.0, 700.0);

        when(customerRepository.findById(1)).thenReturn(Optional.of(customer));
        when(customerRepository.save(any(Customer.class))).thenReturn(updatedCustomer);

        Customer result = customerService.updateCustomer(1, updatedCustomer);

        assertNotNull(result);
        assertEquals("Updated", result.getCustomerName());
        assertEquals("Mumbai", result.getCustomerAddress());
    }

    @Test
    void testUpdateCustomer_NotFound() {
        when(customerRepository.findById(1)).thenReturn(Optional.empty());

        Customer result = customerService.updateCustomer(1, customer);
        assertNull(result);
    }
}
