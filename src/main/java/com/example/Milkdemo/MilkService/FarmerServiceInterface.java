package com.example.Milkdemo.MilkService;

import com.example.Milkdemo.MilkModel.Farmer;

public interface FarmerServiceInterface {
    Farmer saveFarmer(Farmer farmer);

    Farmer getFarmerById(int farmerId);

    boolean deleteFarmerById(int farmerId);

    Farmer updateFarmer(int farmerId, Farmer updatedFarmer);
}
