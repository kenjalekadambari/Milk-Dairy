package com.example.Milkdemo.Exception;

public class DairyOwnerNotFoundException extends RuntimeException{

    public DairyOwnerNotFoundException(String message)
    {
        super(message);
    }
}
