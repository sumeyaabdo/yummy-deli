package com.pluralsight.models;

// BLT inherits from Sandwich
public class BLT extends Sandwich {

    public BLT() {
        super("White", 8, true);

        // Add default BLT ingredients
        addMeat("Bacon");
        addCheese("Cheddar");
        addRegularTopping("Lettuce");
        addRegularTopping("Tomatoes");
        addSauce("Ranch");
    }
}
