package com.mobilebanking;

public abstract class Client {
    private String name;

    public Client() {
        this.name = "Unknown Client";
    }

    public Client(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public abstract void displayInfo();

    public final String getFullDetails() {
        return "Клієнт: " + getName();
    }

    public static void printInfo(Client client) {
        System.out.println("Інформація про клієнта: " + client.getFullDetails());
    }
}