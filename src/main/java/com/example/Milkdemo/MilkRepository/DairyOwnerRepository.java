package com.example.Milkdemo.MilkRepository;

import com.example.Milkdemo.MilkModel.DairyOwner;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DairyOwnerRepository extends JpaRepository<DairyOwner,Integer> {
}
