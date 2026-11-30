package model;

public class Transaction {
    private int transactionId;
    private String accountNumber;
    private double amount;
    private String transactionType;
    private String transactionDate;

    public Transaction(int transactionId,
                       String accountNumber,
                       double amount,
                       String transactionType,
                       String transactionDate) {
        this.transactionId = transactionId;
        this.accountNumber = accountNumber;
        this.amount = amount;
        this.transactionType = transactionType;
        this.transactionDate = transactionDate;
    }

    public int getTransactionId() {
        return transactionId;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getAmount() {
        return amount;
    }

    public String getTransactionType() {
        return transactionType;
    }

    public String getTransactionDate() {
        return transactionDate;
    }
}
