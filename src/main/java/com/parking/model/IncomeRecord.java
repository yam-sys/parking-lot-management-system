package com.parking.model;

import java.math.BigDecimal;
import java.sql.Timestamp;

public class IncomeRecord {
    private int id;
    private int userId;
    private String licensePlate;
    private BigDecimal amount;
    private Timestamp transactionDate;
    private String type; // 'RECHARGE', 'REFUND'
    private String category; // 'TIMES', 'MONTHLY'

    public IncomeRecord() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }
    public String getLicensePlate() { return licensePlate; }
    public void setLicensePlate(String licensePlate) { this.licensePlate = licensePlate; }
    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    public Timestamp getTransactionDate() { return transactionDate; }
    public void setTransactionDate(Timestamp transactionDate) { this.transactionDate = transactionDate; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
}