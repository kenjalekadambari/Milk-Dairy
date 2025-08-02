package com.example.Milkdemo.MilkModel;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.LocalDate;

@Entity
public class DairyOwner {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int orderId;
    private LocalDate date;
    private Double todaysCollection;
    private Double milkOrderAmount;
    private String ownerMobileno;
    private String ownerName;
    private String address;

    public DairyOwner() {

    }

    public DairyOwner(int orderId, LocalDate date, Double todaysCollection, Double milkOrderAmount, String ownerMobileno, String ownerName, String address) {
        this.orderId = orderId;
        this.date = date;
        this.todaysCollection = todaysCollection;
        this.milkOrderAmount = milkOrderAmount;
        this.ownerMobileno = ownerMobileno;
        this.ownerName = ownerName;
        this.address = address;
    }


    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public Double getTodaysCollection() {
        return todaysCollection;
    }

    public void setTodaysCollection(Double todaysCollection) {
        this.todaysCollection = todaysCollection;
    }

    public Double getMilkOrderAmount() {
        return milkOrderAmount;
    }

    public void setMilkOrderAmount(Double milkOrderAmount) {
        this.milkOrderAmount = milkOrderAmount;
    }

    public String getOwnerMobileno() {
        return ownerMobileno;
    }

    public void setOwnerMobileno(String ownerMobileno) {
        this.ownerMobileno = ownerMobileno;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    @Override
    public String toString() {
        return "DairyOwner{" +
                "orderId=" + orderId +
                ", date=" + date +
                ", todaysCollection=" + todaysCollection +
                ", milkOrderAmount=" + milkOrderAmount +
                ", ownerMobileno='" + ownerMobileno + '\'' +
                ", ownerName='" + ownerName + '\'' +
                ", address='" + address + '\'' +
                '}';
    }
}



