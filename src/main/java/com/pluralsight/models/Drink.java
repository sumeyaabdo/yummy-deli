package com.pluralsight.models;

public class Drink {

    // Store the customer's drink selection
    private String size;
    private String flavor;

    // Constructor to create a drink with a size and flavor
    public Drink(String size, String flavor) {
        this.size = size;
        this.flavor = flavor;
    }
    // Get the selected drink size
    public String getSize() {
        return size;
    }

    // Get the selected drink flavor
    public String getFlavor() {
        return flavor;
    }
}
