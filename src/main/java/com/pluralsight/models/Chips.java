package com.pluralsight.models;

public class Chips implements OrderItem {

    // Store the customer's chip selection
    private String type;

    // Constructor to create a chips item
    public Chips(String type) {
        this.type = type;
    }

    public String getType() {
        return type;
    }

    // Return the fixed price for chips
    @Override
    public double getPrice() {
        return 1.50;
    }

    // Display the selected chips and price
    @Override
    public void displayDetails() {
        System.out.println("Chips: " + type);
        System.out.printf("Price: $%.2f%n", getPrice());
    }
}