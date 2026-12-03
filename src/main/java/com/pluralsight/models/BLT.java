package com.pluralsight.models;

// BLT is a signature sandwich that inherits from Sandwich
public class BLT extends Sandwich {

    public BLT(String breadType, int size, boolean toasted) {
        super(breadType, size, toasted);
        // Add default BLT ingredients
        addMeat("Bacon");
        addRegularTopping("Lettuce");
        addRegularTopping("Tomatoes");
        addSauce("Mayo");
    }
}
