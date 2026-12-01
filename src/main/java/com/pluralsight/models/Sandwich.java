package com.pluralsight.models;

public class Sandwich {

    // Basic sandwich information
    private String breadType;
    private int size;
    private boolean toasted;

    // Constructor to create a sandwich
    public Sandwich(String breadType, int size, boolean toasted) {
        this.breadType = breadType;
        this.size = size;
        this.toasted = toasted;

    }
    // Get the selected bread type
    public String getBreadType() {
        return breadType;
    }

    // Get the sandwich size
    public int getSize() {
        return size;
    }

    // Check if the sandwich is toasted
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

}
