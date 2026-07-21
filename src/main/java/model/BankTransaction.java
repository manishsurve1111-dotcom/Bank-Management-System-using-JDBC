package model;

import java.math.BigDecimal;
import java.sql.Timestamp;

public class BankTransaction {

    private long transactionId;
    private String accountNo;
    private TransactionType type;
    private double amount;
    private double balance;
    private TransactionStatus status;
    private String reason;
    private Timestamp transactionAt;

    public BankTransaction() {
    }

    public BankTransaction(long transactionId,
                           String accountNo,
                           TransactionType type,
                           double amount,
                           double balance,
                           TransactionStatus status,
                           String reason,
                           Timestamp transactionAt)
    {

        this.transactionId = transactionId;
        this.accountNo = accountNo;
        this.type = type;
        this.amount = amount;
        this.balance = balance;
        this.status = status;
        this.reason = reason;
        this.transactionAt = transactionAt;
    }

    public long getTransactionId() {
        return transactionId;
    }

    public String getAccountNo() {
        return accountNo;
    }

    public TransactionType getType() {
        return type;
    }

    public double getAmount() {
        return amount;
    }

    public double getBalance() {
        return balance;
    }

    public TransactionStatus getStatus() {
        return status;
    }

    public String getReason() {
        return reason;
    }

    public Timestamp getTransactionAt() {
        return transactionAt;
    }
}