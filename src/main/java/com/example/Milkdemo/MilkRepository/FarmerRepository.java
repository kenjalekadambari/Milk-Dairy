package com.example.Milkdemo.MilkRepository;

import com.example.Milkdemo.MilkModel.Farmer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FarmerRepository extends JpaRepository<Farmer,Integer> {

}
