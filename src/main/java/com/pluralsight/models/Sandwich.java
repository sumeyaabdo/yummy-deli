package com.pluralsight.models;

import java.util.ArrayList;

public class Sandwich implements OrderItem {

    // Basic sandwich information
    private String breadType;
    private int size;
    private boolean toasted;

    // Lists to store the customer's selected toppings
    private ArrayList<String> meats;
    private ArrayList<String> cheeses;
    private ArrayList<String> regularToppings;
    private ArrayList<String> sauces;
    private ArrayList<String> sides;

    // Store extra meat and cheese selections
    private ArrayList<String> extraMeats;
    private ArrayList<String> extraCheeses;

    // Constructor to create a sandwich
    public Sandwich(String breadType, int size, boolean toasted) {
        this.breadType = breadType;
        this.size = size;
        this.toasted = toasted;

        // Initialize empty topping lists for each sandwich
        this.meats = new ArrayList<>();
        this.cheeses = new ArrayList<>();
        this.regularToppings = new ArrayList<>();
        this.sauces = new ArrayList<>();
        this.sides = new ArrayList<>();

        // Initialize extra topping lists
        this.extraMeats = new ArrayList<>();
        this.extraCheeses = new ArrayList<>();

    }

    public String getBreadType() {
        return breadType;
    }

    public int getSize() {
        return size;
    }

    public boolean isToasted() {
        return toasted;
    }

    // Update the bread type
    public void setBreadType(String breadType) {
        this.breadType = breadType;
    }

    // Update the sandwich size
    public void setSize(int size) {
        this.size = size;
    }

    // Update the toasted option
    public void setToasted(boolean toasted) {
        this.toasted = toasted;
    }

    // Add meat to the sandwich
    public void addMeat(String meat) {
        meats.add(meat);
    }

    // Add cheese to the sandwich
    public void addCheese(String cheese) {
        cheeses.add(cheese);
    }

    // Add a regular topping to the sandwich
    public void addRegularTopping(String topping) {
        regularToppings.add(topping);
    }

    // Add sauce to the sandwich
    public void addSauce(String sauce) {
        sauces.add(sauce);
    }

    // Add a free side to the sandwich
    public void addSide(String side) {
        sides.add(side);
    }

    // Add an extra portion of meat
    public void addExtraMeat(String meat) {
        extraMeats.add(meat);
    }

    // Add an extra portion of cheese
    public void addExtraCheese(String cheese) {
        extraCheeses.add(cheese);
    }

    // Calculate the base price based on sandwich size
    public double getBasePrice() {
        switch (size) {
            case 4:
                return 5.50;
            case 8:
                return 7.00;
            case 12:
                return 8.50;
            default:
                return 0.0;
        }
    }

    // Calculate the total price of regular and extra meat
    public double getMeatPrice() {
        switch (size) {
            case 4:
                return meats.size() * 1.00 + extraMeats.size() * 0.50;
            case 8:
                return meats.size() * 2.00 + extraMeats.size() * 1.00;
            case 12:
                return meats.size() * 3.00 + extraMeats.size() * 1.50;
            default:
                return 0.0;
        }
    }

    // Calculate the total price of regular and extra cheese
    public double getCheesePrice() {
        switch (size) {
            case 4:
                return cheeses.size() * 0.75 + extraCheeses.size() * 0.30;
            case 8:
                return cheeses.size() * 1.50 + extraCheeses.size() * 0.60;
            case 12:
                return cheeses.size() * 2.25 + extraCheeses.size() * 0.90;
            default:
                return 0.0;
        }
    }

    // Calculate the final sandwich price including premium toppings
    @Override
    public double getPrice() {
        return getBasePrice() + getMeatPrice() + getCheesePrice();
    }

    // Display the sandwich details and final price
    @Override
    public void displayDetails() {
        System.out.println("Sandwich Size: " + size + " inches");
        System.out.println("Bread: " + breadType);
        System.out.println("Toasted: " + (toasted ? "Yes" : "No"));
        System.out.println("Meats: " + meats);
        System.out.println("Extra Meats: " + extraMeats);
        System.out.println("Cheeses: " + cheeses);
        System.out.println("Extra Cheeses: " + extraCheeses);
        System.out.println("Regular Toppings: " + regularToppings);
        System.out.println("Sauces: " + sauces);
        System.out.println("Sides: " + sides);
        System.out.printf("Price: $%.2f%n", getPrice());
    }

    // Provide access to sandwich ingredients for receipt generation
    public ArrayList<String> getMeats() {
        return meats;
    }

    public ArrayList<String> getExtraMeats() {
        return extraMeats;
    }

    public ArrayList<String> getCheeses() {
        return cheeses;
    }

    public ArrayList<String> getExtraCheeses() {
        return extraCheeses;
    }

    public ArrayList<String> getRegularToppings() {
        return regularToppings;
    }

    public ArrayList<String> getSauces() {
        return sauces;
    }

    public ArrayList<String> getSides() {
        return sides;
    }

    // Remove meat from the sandwich
    public void removeMeat(String meat) {
        meats.remove(meat);
        extraMeats.remove(meat);
    }

    // Remove cheese from the sandwich
    public void removeCheese(String cheese) {
        cheeses.remove(cheese);
        extraCheeses.remove(cheese);
    }

    // Remove a regular topping
    public void removeRegularTopping(String topping) {
        regularToppings.remove(topping);
    }

    // Remove a sauce
    public void removeSauce(String sauce) {
        sauces.remove(sauce);
    }

    // Remove a side
    public void removeSide(String side) {
        sides.remove(side);
    }

}
