package com.example.Milkdemo.MilkController;

import com.example.Milkdemo.MilkModel.DairyOwner;
import com.example.Milkdemo.MilkService.DairyOwnerServiceInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/dairyOwner")
@CrossOrigin(origins = "*")

public class DairyOwnerController {
    @Autowired
    public DairyOwnerServiceInterface dairyOwnerServiceInterface;

    @PostMapping("/saveDairyOwner")
    DairyOwner saveDairyOwner(@RequestBody DairyOwner dairyOwner)
    {
        return dairyOwnerServiceInterface.saveDairyOwner(dairyOwner);
    }

    @GetMapping("/{orderId}")
    DairyOwner getDairyOwnerById(@PathVariable int orderId)
    {
        return dairyOwnerServiceInterface.getDairyOwnerById(orderId);
    }

    @DeleteMapping("/{orderId}")
    String deleteDairyOwnerById(@PathVariable int orderId)
    {
        boolean deleted = dairyOwnerServiceInterface.deleteDairyOwnerById(orderId);
        if(deleted)
        {
            return "Dairy Owner deleted successfully.";
        }
        else
        {
            return "Dairy Owner not found.";
        }
    }

    @PutMapping("/{id}")
    public DairyOwner updateDairyOwner(@PathVariable int orderId,@RequestBody DairyOwner updatedairyOwner)
    {
        DairyOwner dairyOwner = dairyOwnerServiceInterface.updateDairyOwner(orderId,updatedairyOwner);
        if(dairyOwner != null)
        {
            return dairyOwner;
        }
        else
        {
            return null;
        }
    }
}


