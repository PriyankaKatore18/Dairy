package com.pr1.Dairy.Model;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int customerId;
    private String customerName;
    private String customerMobileNo;
    private String customerAddress;
    private String customerLocation;
    private LocalDate date;
    private Double milkDemand;
    private Double todaysOutstanding;
    private Double overallOutstading;

    @Version
    private int version;

    // Default constructor


    public Customer() {}

    // Constructor with field
    public Customer(int customerId, String customerName, String customerMobileNo, String customerAddress, String customerLocation, LocalDate date, Double milkDemand, Double todaysOutstanding, Double overallOutstading) {
        this.customerId = customerId;
        this.customerName = customerName;
        this.customerMobileNo = customerMobileNo;
        this.customerAddress = customerAddress;
        this.customerLocation = customerLocation;
        this.date = date;
        this.milkDemand = milkDemand;
        this.todaysOutstanding = todaysOutstanding;
        this.overallOutstading = overallOutstading;
    }

    // Getters Setters
    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getCustomerMobileNo() {
        return customerMobileNo;
    }

    public void setCustomerMobileNo(String customerMobileNo) {
        this.customerMobileNo = customerMobileNo;
    }

    public String getCustomerAddress() {
        return customerAddress;
    }

    public void setCustomerAddress(String customerAddress) {
        this.customerAddress = customerAddress;
    }

    public String getCustomerLocation() {
        return customerLocation;
    }

    public void setCustomerLocation(String customerLocation) {
        this.customerLocation = customerLocation;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public Double getMilkDemand() {
        return milkDemand;
    }

    public void setMilkDemand(Double milkDemand) {
        this.milkDemand = milkDemand;
    }

    public Double getTodaysOutstanding() {
        return todaysOutstanding;
    }

    public void setTodaysOutstanding(Double todaysOutstanding) {
        this.todaysOutstanding = todaysOutstanding;
    }

    public Double getOverallOutstading() {
        return overallOutstading;
    }

    public void setOverallOutstading(Double overallOutstading) {
        this.overallOutstading = overallOutstading;
    }

    // toString method
    @Override
    public String toString() {
        return "Customer{" +
                "customerId=" + customerId +
                ", customerName='" + customerName + '\'' +
                ", customerMobileNo='" + customerMobileNo + '\'' +
                ", customerAddress='" + customerAddress + '\'' +
                ", customerLocation='" + customerLocation + '\'' +
                ", date=" + date +
                ", milkDemand=" + milkDemand +
                ", todaysOutstanding=" + todaysOutstanding +
                ", overallOutstading=" + overallOutstading +
                '}';
    }
}
