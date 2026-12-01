package com.pluralsight.models;

import java.util.ArrayList;

public class Order {

    // Store all items selected by the customer
    private ArrayList<Sandwich> sandwiches;
    private ArrayList<Drink> drinks;
    private ArrayList<Chips> chips;

    // Initialize empty lists when a new order is created
    public Order() {
        this.sandwiches = new ArrayList<>();
        this.drinks = new ArrayList<>();
        this.chips = new ArrayList<>();
    }
}
