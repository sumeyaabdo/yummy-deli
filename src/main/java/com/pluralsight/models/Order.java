package com.pluralsight.models;

import java.util.ArrayList;

public class Order {

    // Store all items selected by the customer
    private ArrayList<Sandwich> sandwiches;
    private ArrayList<Drink> drinks;
    private ArrayList<Chips> chips;
    // Store all items in the order they were added
    private ArrayList<OrderItem> items;


    // Initialize empty lists when a new order is created
    public Order() {
        this.sandwiches = new ArrayList<>();
        this.drinks = new ArrayList<>();
        this.chips = new ArrayList<>();
        this.items = new ArrayList<>();
    }

     // Add a sandwich to the customer's order
     // Add a sandwich to the order
     public void addSandwich(Sandwich sandwich) {
         sandwiches.add(sandwich);
         items.add(sandwich);
     }

    // Add a drink to the order
    public void addDrink(Drink drink) {
        drinks.add(drink);
        items.add(drink);
    }

    // Add chips to the order
    public void addChips(Chips chip) {
        chips.add(chip);
        items.add(chip);
    }

    // Calculate the total price of all items in the order
    public double getTotal() {
        double total = 0.0;

        // Add all sandwich prices
        for (Sandwich sandwich : sandwiches) {
            total += sandwich.getPrice();
        }

        // Add all drink prices
        for (Drink drink : drinks) {
            total += drink.getPrice();
        }

        // Add all chip prices
        for (Chips chip : chips) {
            total += chip.getPrice();
        }

        return total;
    }

    // Display all items selected by the customer
    public void displayDetails() {
        System.out.println("===== ORDER SUMMARY =====");

        // Display all sandwiches
        for (Sandwich sandwich : sandwiches) {
            sandwich.displayDetails();
            System.out.println();
        }

        // Display all drinks
        for (Drink drink : drinks) {
            drink.displayDetails();
            System.out.println();
        }

        // Display all chips
        for (Chips chip : chips) {
            chip.displayDetails();
            System.out.println();
        }

        // Display the final order total
        System.out.printf("Total: $%.2f%n", getTotal());
    }

    // Get all sandwiches in the order
    public ArrayList<Sandwich> getSandwiches() {
        return sandwiches;
    }

    // Get all drinks in the order
    public ArrayList<Drink> getDrinks() {
        return drinks;
    }

    // Get all chips in the order
    public ArrayList<Chips> getChips() {
        return chips;
    }

}
