package model;

import java.math.BigDecimal;
import java.sql.Timestamp;

public class Account {

    private String accountNo;
    private int customerId;
    private String ifscCode;
    private String branch;
    private BigDecimal balance;
    private Timestamp createdAt;

    public Account() {
    }

    public Account(String accountNo,
                   int customerId,
                   String ifscCode,
                   String branch,
                   BigDecimal balance,
                   Timestamp createdAt) {
        this.accountNo = accountNo;
        this.customerId = customerId;
        this.ifscCode = ifscCode;
        this.branch = branch;
        this.balance = balance;
        this.createdAt = createdAt;
    }

    public String getAccountNo() {
        return accountNo;
    }

    public void setAccountNo(String accountNo) {
        this.accountNo = accountNo;
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public String getIfscCode() {
        return ifscCode;
    }

    public void setIfscCode(String ifscCode) {
        this.ifscCode = ifscCode;
    }

    public String getBranch() {
        return branch;
    }

    public void setBranch(String branch) {
        this.branch = branch;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }


    public Timestamp getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }
}