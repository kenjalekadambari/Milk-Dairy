package com.example.Milkdemo.MilkService;

import com.example.Milkdemo.MilkModel.DairyOwner;
import com.example.Milkdemo.MilkRepository.DairyOwnerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service

public class DairyOwnerServiceImp implements DairyOwnerServiceInterface{

    @Autowired
    public DairyOwnerRepository dairyOwnerRepository;


    @Override
    public DairyOwner saveDairyOwner(DairyOwner dairyOwner)
    {
        if (dairyOwner.getOwnerName()==null || dairyOwner.getOwnerName().trim().isEmpty()){
            throw new IllegalArgumentException("Owner name must not be empty or null.");
        } else if (dairyOwner.getOwnerName().length()<2 || dairyOwner.getOwnerName().length()>50) {
            throw new IllegalArgumentException("Owner name must be between 2 and 50 characters.");
        } else if (dairyOwner.getOwnerMobileno()==null || !dairyOwner.getOwnerMobileno().matches("^[0-9]{10}$")) {
            throw new IllegalArgumentException("Mobile number must be exactly 10 digit");
        } else if (dairyOwner.getAddress()==null || dairyOwner.getAddress().trim().isEmpty()) {
            throw new IllegalArgumentException("Address must not be empty");
        } else if (dairyOwner.getAddress().length()<5 || dairyOwner.getAddress().length()>100) {
            throw new IllegalArgumentException("Address must be between 5 and 100 characters");
        } else if (dairyOwner.getDate()==null) {
            throw new IllegalArgumentException("Data must be provided");
        } else if (dairyOwner.getMilkOrderAmount()==null ) {
            throw new IllegalArgumentException("Milk Order Amount must not be null");
        } else if (dairyOwner.getMilkOrderAmount()<0) {
            throw new IllegalArgumentException("Milk Order Amount must be 0 or a positive number");
        } else if (dairyOwner.getTodaysCollection()==null) {
            throw new IllegalArgumentException("Total Collection must not be null");
        } else if (dairyOwner.getTodaysCollection()<0) {
            throw new IllegalArgumentException("Total Collection must be 0 or a positive number");

        }
        return dairyOwnerRepository.save(dairyOwner);
    }

    @Override
    public DairyOwner getDairyOwnerById(int orderId)
    {
        return dairyOwnerRepository.findById(orderId).orElse(null);
    }

    @Override
    public boolean deleteDairyOwnerById(int orderId)
    {
        if(dairyOwnerRepository.existsById(orderId))
        {
            dairyOwnerRepository.deleteById(orderId);
            return true;
        }
        else
        {
            return false;
        }
    }

    @Override
    public DairyOwner updateDairyOwner(int orderId, DairyOwner updatedairyOwner)
    {
        DairyOwner existingDairyOwner = dairyOwnerRepository.findById(orderId).orElse(null);
        if(existingDairyOwner != null)
        {
            existingDairyOwner.setDate(updatedairyOwner.getDate());
            existingDairyOwner.setTodaysCollection(updatedairyOwner.getTodaysCollection());
            existingDairyOwner.setMilkOrderAmount(updatedairyOwner.getMilkOrderAmount());
            existingDairyOwner.setOwnerName(updatedairyOwner.getOwnerName());
            existingDairyOwner.setAddress(updatedairyOwner.getAddress());
            return dairyOwnerRepository.save(existingDairyOwner);
        }
        else
        {
            return null;
        }
    }

}
