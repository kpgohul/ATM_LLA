package com.gohul.model;

public class TransactionDetails {

    private static long idSetter = 1;
    private Long id;
    private Long accNum;
    private String remark;
    private String type;
    private String Amount;

    public TransactionDetails( long accNum, String remark, String type, String amount) {
        this.accNum = accNum;
        this.id = idSetter++;
        this.remark = remark;
        this.type = type;
        Amount = amount;
    }

    public static long getIdSetter() {
        return idSetter;
    }

    public static void setIdSetter(long idSetter) {
        TransactionDetails.idSetter = idSetter;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getAmount() {
        return Amount;
    }

    public void setAmount(String amount) {
        Amount = amount;
    }

    public Long getAccNum() {
        return accNum;
    }

    public void setAccNum(Long accNum) {
        this.accNum = accNum;
    }
}
