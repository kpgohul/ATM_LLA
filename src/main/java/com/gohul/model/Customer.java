package com.gohul.model;

public class Customer {

    private int accNo;
    private String accHolder;
    private int pinNumber;
    private String accBalance;

    public Customer(int accNo, String accHolder, int pinNumber, String accBalance) {
        this.accNo = accNo;
        this.accHolder = accHolder;
        this.pinNumber = pinNumber;
        this.accBalance = accBalance;
    }

    public int getAccNo() {
        return accNo;
    }

    public void setAccNo(int accNo) {
        this.accNo = accNo;
    }

    public String getAccHolder() {
        return accHolder;
    }

    public void setAccHolder(String accHolder) {
        this.accHolder = accHolder;
    }

    public int getPinNumber() {
        return pinNumber;
    }

    public void setPinNumber(int pinNumber) {
        this.pinNumber = pinNumber;
    }

    public String getAccBalance() {
        return accBalance;
    }

    public void setAccBalance(String accBalance) {
        this.accBalance = accBalance;
    }
}
