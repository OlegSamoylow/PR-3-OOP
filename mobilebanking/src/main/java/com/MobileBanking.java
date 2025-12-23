package com.mobilebanking;

import com.google.inject.Guice;
import com.google.inject.Inject;
import com.google.inject.Injector;

import java.util.ArrayList;
import java.util.List;

public class MobileBanking {
    private List<Client> clients = new ArrayList<>();
    private TransactionService transactionService;

    @Inject
    public MobileBanking(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    public void performTransfer(BankClient sender, BankClient receiver, double amount, String description) {
        System.out.println("=== Виконання переказу ===");
        System.out.println("Від: " + sender.getName() + " → До: " + receiver.getName());
        System.out.println("Сума: " + amount + " грн, Опис: " + description);

        Transaction outgoing = new Transaction(-amount, "Переказ до " + receiver.getName() + ": " + description);
        Transaction incoming = new Transaction(amount, "Надходження від " + sender.getName() + ": " + description);

        sender.addTransaction(outgoing);
        receiver.addTransaction(incoming);

        transactionService.saveTransaction(outgoing);
        transactionService.saveTransaction(incoming);

        System.out.println("Переказ успішно виконано!");
        System.out.println("--------------------------------------------------");
    }

    public static void main(String[] args) {
        System.out.println("=== Демонстрація мобільного банкінгу ===\n");

        Injector injector = Guice.createInjector(new MobileBankingModule());
        MobileBanking app = injector.getInstance(MobileBanking.class);

        BankClient client1 = new BankClient("Олег", 10000.0);
        BankClient client2 = new BankClient("Андрій", 3000.0);

        app.clients.add(client1);
        app.clients.add(client2);

        client1.requestConsultation("Як підключити push-повідомлення?");

        app.performTransfer(client1, client2, 2000.0, "Повернення боргу");

        client1.viewAccount();
        client2.viewAccount();

        Transaction disputed = client1.getTransactionHistory().get(0);
        client1.disputeTransaction(disputed);

        client1.viewAccount();

        System.out.println("Демонстрація поліморфізму:");
        for (Client c : app.clients) {
            c.displayInfo();
            Client.printInfo(c);
        }
    }
}