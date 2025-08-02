package com.example.Milkdemo.MilkService;

import com.example.Milkdemo.MilkModel.DairyOwner;

public interface DairyOwnerServiceInterface {
    DairyOwner saveDairyOwner(DairyOwner dairyOwner);

    DairyOwner getDairyOwnerById(int orderId);

    boolean deleteDairyOwnerById(int orderId);

    DairyOwner updateDairyOwner(int orderId, DairyOwner updatedairyOwner);
}
