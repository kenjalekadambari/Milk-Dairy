package com.example.Milkdemo.MilkController;

import com.example.Milkdemo.MilkModel.Customer;
import com.example.Milkdemo.MilkService.CustomerServiceInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/customer")
@CrossOrigin(origins = "*")
public class CustomerController {

    @Autowired
    private CustomerServiceInterface customerServiceInterface;


    @PostMapping("/saveCustomer")
    public Customer saveCustomer(@RequestBody Customer customer) {
        return customerServiceInterface.saveCustomer(customer);
    }


    @GetMapping("/{customerId}")
    public Customer getCustomerById(@PathVariable int customerId) {
        return customerServiceInterface.getCustomerById(customerId);
    }

    @DeleteMapping("/{customerId}")
    public String deleteCustomerById(@PathVariable int customerId) {
        boolean deleted = customerServiceInterface.deleteCustomerById(customerId);
        return deleted ? "Customer deleted successfully." : "Customer not found or could not be deleted.";
    }


    @PutMapping("/{customerId}")
    public Customer updateCustomer(@PathVariable int customerId, @RequestBody Customer updatedCustomer) {
        return customerServiceInterface.updateCustomer(customerId, updatedCustomer);
    }
}
