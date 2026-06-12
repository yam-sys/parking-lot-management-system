package com.parking.model;

import java.sql.Date;

public class Vehicle {
    private int id;
    private int userId;
    private String licensePlate;
    private int remainingTimes;
    private Date expiryDate;

    public Vehicle() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }
    public String getLicensePlate() { return licensePlate; }
    public void setLicensePlate(String licensePlate) { this.licensePlate = licensePlate; }
    public int getRemainingTimes() { return remainingTimes; }
    public void setRemainingTimes(int remainingTimes) { this.remainingTimes = remainingTimes; }
    public Date getExpiryDate() { return expiryDate; }
    public void setExpiryDate(Date expiryDate) { this.expiryDate = expiryDate; }
}