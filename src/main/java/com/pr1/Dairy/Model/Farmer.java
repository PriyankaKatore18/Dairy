package com.pr1.Dairy.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.LocalDate;

@Entity
public class Farmer
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int farmerId;
    private String farmerName;
    private String farmerMobileNo;
    private String farmerAddress;
    private LocalDate date;
    private Double milkDispatch;
    private Double totalAmount;

    // Default Constructor
    public Farmer() {
    }

    // Constructor with field
    public Farmer(int farmerId, String farmerName, String farmerMobileNo, String farmerAddress, LocalDate date, Double milkDispatch, Double totalAmount) {
        this.farmerId = farmerId;
        this.farmerName = farmerName;
        this.farmerMobileNo = farmerMobileNo;
        this.farmerAddress = farmerAddress;
        this.date = date;
        this.milkDispatch = milkDispatch;
        this.totalAmount = totalAmount;
    }

    // Getter Setter
    public int getFarmerId() {
        return farmerId;
    }

    public void setFarmerId(int farmerId) {
        this.farmerId = farmerId;
    }

    public String getFarmerName() {
        return farmerName;
    }

    public void setFarmerName(String farmerName) {
        this.farmerName = farmerName;
    }

    public String getFarmerMobileNo() {
        return farmerMobileNo;
    }

    public void setFarmerMobileNo(String farmerMobileNo) {
        this.farmerMobileNo = farmerMobileNo;
    }

    public String getFarmerAddress() {
        return farmerAddress;
    }

    public void setFarmerAddress(String farmerAddress) {
        this.farmerAddress = farmerAddress;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public Double getMilkDispatch() {
        return milkDispatch;
    }

    public void setMilkDispatch(Double milkDispatch) {
        this.milkDispatch = milkDispatch;
    }

    public Double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(Double totalAmount) {
        this.totalAmount = totalAmount;
    }

    @Override
    public String toString() {
        return "Farmer{" +
                "farmerId=" + farmerId +
                ", farmerName='" + farmerName + '\'' +
                ", farmerMobileNo='" + farmerMobileNo + '\'' +
                ", farmerAddress='" + farmerAddress + '\'' +
                ", date=" + date +
                ", milkDispatch=" + milkDispatch +
                ", totalAmount=" + totalAmount +
                '}';
    }
}
