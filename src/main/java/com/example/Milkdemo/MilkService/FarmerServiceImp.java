package com.example.Milkdemo.MilkService;

import com.example.Milkdemo.MilkModel.Farmer;
import com.example.Milkdemo.MilkRepository.FarmerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class FarmerServiceImp implements FarmerServiceInterface {

    @Autowired
    public FarmerRepository farmerRepository;

    @Override
    public Farmer saveFarmer(Farmer farmer) {
        // Validate farmer name
        if (farmer.getFarmerName() == null || farmer.getFarmerName().trim().isEmpty()) {
            throw new IllegalArgumentException("Farmer name must not be empty or null");
        } else if (farmer.getFarmerName().length() < 2 || farmer.getFarmerName().length() > 100) {
            throw new IllegalArgumentException("Farmer name must be between 2 and 100 characters");
        }

        // Validate mobile number
        if (farmer.getFarmerMoblieno() == null || !farmer.getFarmerMoblieno().matches("^[0-9]{10}$")) {
            throw new IllegalArgumentException("Mobile number must be exactly 10 digits");
        }

        // Validate address
        if (farmer.getFarmerAddress() == null || farmer.getFarmerAddress().trim().isEmpty()) {
            throw new IllegalArgumentException("Farmer address must not be empty");
        } else if (farmer.getFarmerAddress().length() < 5 || farmer.getFarmerAddress().length() > 100) {
            throw new IllegalArgumentException("Address must be between 5 and 100 characters");
        }

        // Validate date
        if (farmer.getDate() == null) {
            throw new IllegalArgumentException("Date must be provided");
        }

        // Validate milk dispatch
        if (farmer.getMilkDispatch() == null) {
            throw new IllegalArgumentException("Milk dispatch amount must not be null");
        } else if (farmer.getMilkDispatch() < 0) {
            throw new IllegalArgumentException("Milk dispatch amount must be 0 or a positive number");
        }

        // Validate total amount
        if (farmer.getTotalAmount() == null) {
            throw new IllegalArgumentException("Total amount must not be null");
        }

        return farmerRepository.save(farmer);
    }

    @Override
    public Farmer getFarmerById(int farmerId) {
        return farmerRepository.findById(farmerId).orElse(null);
    }

    @Override
    public boolean deleteFarmerById(int farmerId) {
        if (farmerRepository.existsById(farmerId)) {
            farmerRepository.deleteById(farmerId);
            return true;
        } else {
            return false;
        }
    }

    @Override
    public Farmer updateFarmer(int farmerId, Farmer updatedFarmer) {
        Farmer existingFarmer = farmerRepository.findById(farmerId).orElse(null);
        if (existingFarmer != null) {
            existingFarmer.setFarmerName(updatedFarmer.getFarmerName());
            existingFarmer.setFarmerMoblieno(updatedFarmer.getFarmerMoblieno());
            existingFarmer.setFarmerAddress(updatedFarmer.getFarmerAddress());
            existingFarmer.setDate(updatedFarmer.getDate());
            existingFarmer.setMilkDispatch(updatedFarmer.getMilkDispatch());
            existingFarmer.setTotalAmount(updatedFarmer.getTotalAmount());

            return farmerRepository.save(existingFarmer);
        } else {
            return null;
        }
    }
}
