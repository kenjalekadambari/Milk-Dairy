package com.example.Milkdemo.MilkService;

import com.example.Milkdemo.MilkModel.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerServiceInterface {
    

    Customer saveCustomer(Customer customer);



    Customer getCustomerById(int customerId);

    boolean deleteCustomerById(int customerId);

    Customer updateCustomer(int customerId, Customer updatedCustomer);
}
