package com.pluralsight.models;

public class Chips {

    // Store the customer's chip selection
    private String type;

    // Constructor to create a chips item
    public Chips(String type) {
        this.type = type;
    }

    // Get the selected chip type
    public String getType() {
        return type;
    }

    // Return the fixed price for chips
    public double getPrice() {
        return 1.50;
    }
}