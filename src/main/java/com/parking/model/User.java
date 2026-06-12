package com.parking.model;

import java.sql.Timestamp;

public class User {
    private int id;
    private String username;
    private String password;
    private String phone;
    private String cardType; // 'TIMES' or 'MONTHLY'
    private Timestamp registerDate;

    public User() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getCardType() { return cardType; }
    public void setCardType(String cardType) { this.cardType = cardType; }
    public Timestamp getRegisterDate() { return registerDate; }
    public void setRegisterDate(Timestamp registerDate) { this.registerDate = registerDate; }
}