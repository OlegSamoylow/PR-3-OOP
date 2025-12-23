package com.mobilebanking;

public class Transaction {
    private double amount;
    private String description;
    private boolean disputed = false;

    public Transaction(double amount, String description) {
        this.amount = amount;
        this.description = description;
    }

    public double getAmount() {
        return amount;
    }

    public String getDescription() {
        return description;
    }

    public boolean isDisputed() {
        return disputed;
    }

    public void setDisputed(boolean disputed) {
        this.disputed = disputed;
    }

    @Override
    public String toString() {
        return "Транзакція: " + description + ", Сума: " + amount + " грн" +
               (disputed ? " (оскаржено)" : "");
    }
}