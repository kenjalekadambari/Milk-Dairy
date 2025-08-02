package com.example.Milkdemo.Exception;

public class FarmerNotFoundException extends RuntimeException{

    public FarmerNotFoundException(String message)
    {
        super(message);
    }
}
