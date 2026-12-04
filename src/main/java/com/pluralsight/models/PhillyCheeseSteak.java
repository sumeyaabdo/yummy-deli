package com.pluralsight.models;

// Philly Cheese Steak inherits from Sandwich
public class PhillyCheeseSteak extends Sandwich {

    public PhillyCheeseSteak() {
        super("White", 8, true);

        // Add default Philly Cheese Steak ingredients
        addMeat("Steak");
        addCheese("American");
        addRegularTopping("Peppers");
        addSauce("Mayo");
    }
}
