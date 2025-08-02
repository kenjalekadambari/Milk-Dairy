package com.example.Milkdemo.MilkRepository;

import com.example.Milkdemo.MilkModel.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;


public interface CustomerRepository extends JpaRepository<Customer, Integer> {

}
