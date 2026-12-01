package com.pluralsight.ui;

import java.util.Scanner;

public class UserInterface {

    // Scanner to read customer input
    private Scanner scanner;

    // Initialize Scanner when the user interface is created
    public UserInterface() {
        this.scanner = new Scanner(System.in);
    }

    // Display the main menu for customers
    public void display() {
        System.out.println("==========================");
        System.out.println("   Welcome to Yummy Deli!");
        System.out.println("==========================");
        System.out.println("1) New Order");
        System.out.println("0) Exit");
        System.out.print("Please select an option: ");
    }
}