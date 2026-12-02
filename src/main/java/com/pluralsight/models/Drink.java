package com.pluralsight.models;

public class Drink implements OrderItem {

    // Store the customer's drink selection
    private String size;
    private String flavor;

    // Constructor to create a drink with a size and flavor
    public Drink(String size, String flavor) {
        this.size = size;
        this.flavor = flavor;
    }

    public String getSize() {
        return size;
    }

    public String getFlavor() {
        return flavor;
    }

    // Calculate the drink price based on the selected size
    @Override
    public double getPrice() {
        switch (size) {
            case "Small":
                return 2.00;
            case "Medium":
                return 2.50;
            case "Large":
                return 3.00;
            default:
                return 0.0;
        }
    }

    // Display the selected drink and its price
    @Override
    public void displayDetails() {
        System.out.println("Drink Size: " + size);
        System.out.println("Flavor: " + flavor);
        System.out.printf("Price: $%.2f%n", getPrice());
    }

}
