package com.mobilebanking;

import java.util.ArrayList;
import java.util.List;

public class BankClient extends Client implements ConsultationEligible {
    private double accountBalance;
    private List<Transaction> transactionHistory = new ArrayList<>();

    public BankClient() {
        super();
        this.accountBalance = 0.0;
    }

    public BankClient(String name) {
        super(name);
        this.accountBalance = 0.0;
    }

    public BankClient(String name, double initialBalance) {
        super(name);
        this.accountBalance = initialBalance;
    }

    @Override
    public void requestConsultation(String question) {
        System.out.println("Клієнт " + getName() + " отримує консультацію: " + question);
        System.out.println("Консультант: Ваше питання оброблено. Дякуємо за звернення!");
        System.out.println("--------------------------------------------------");
    }

    public void viewAccount() {
        System.out.println("=== Перегляд рахунку ===");
        System.out.println(getFullDetails() + ", Баланс: " + accountBalance + " грн");
        System.out.println("Історія транзакцій:");
        if (transactionHistory.isEmpty()) {
            System.out.println("  - Немає транзакцій");
        } else {
            for (Transaction t : transactionHistory) {
                System.out.println("  " + t);
            }
        }
        System.out.println("--------------------------------------------------");
    }

    public void addTransaction(Transaction transaction) {
        transactionHistory.add(transaction);
        if (!transaction.isDisputed()) {
            accountBalance += transaction.getAmount();
        }
    }

    public void disputeTransaction(Transaction transaction) {
        if (transactionHistory.contains(transaction)) {
            transaction.setDisputed(true);
            System.out.println("Клієнт " + getName() + " оскаржує транзакцію: " + transaction.getDescription());
            System.out.println("Спір зареєстровано. Кошти тимчасово заблоковано.");
            System.out.println("--------------------------------------------------");
        }
    }

    public List<Transaction> getTransactionHistory() {
        return transactionHistory;
    }

    @Override
    public void displayInfo() {
        System.out.println(getFullDetails() + ", Баланс: " + accountBalance + " грн");
    }
}

interface ConsultationEligible {
    void requestConsultation(String question);
}