package com.pluralsight.ui;
import com.pluralsight.models.Order;
import com.pluralsight.models.Sandwich;

import java.util.Scanner;

public class UserInterface {

    // Scanner to read customer input
    private Scanner scanner;

    // Initialize Scanner when the user interface is created
    public UserInterface() {
        this.scanner = new Scanner(System.in);
    }

    // Display the home menu until the customer chooses to exit
    public void display() {
        boolean running = true;

        while (running) {
            System.out.println("==========================");
            System.out.println("   Welcome to Yummy Deli!");
            System.out.println("==========================");
            System.out.println("1) New Order");
            System.out.println("0) Exit");
            System.out.print("Please select an option: ");

            // Read the customer's menu selection
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    // Open the order menu when the customer starts a new order
                    displayOrderMenu();
                    break;

                case "0":
                    System.out.println("Thank you for visiting Yummy Deli!");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }

    // Display the order menu until checkout or cancellation
    public void displayOrderMenu() {

        // Create an empty order for each new customer order
        Order order = new Order();

        boolean ordering = true;

        while (ordering) {
            System.out.println();
            System.out.println("==========================");
            System.out.println("       ORDER MENU");
            System.out.println("==========================");
            System.out.println("1) Add Sandwich");
            System.out.println("2) Add Drink");
            System.out.println("3) Add Chips");
            System.out.println("4) Checkout");
            System.out.println("0) Cancel Order");
            System.out.print("Please select an option: ");

            // Read the customer's order selection
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    addSandwich(order);
                    break;

                case "2":
                    System.out.println("Adding drink...");
                    break;

                case "3":
                    System.out.println("Adding chips...");
                    break;

                case "4":
                    System.out.println("Checking out...");
                    ordering = false;
                    break;

                case "0":
                    System.out.println("Order canceled.");
                    ordering = false;
                    break;

                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }
    // Allow the customer to customize a sandwich
    public void addSandwich(Order order) {
        System.out.println();
        System.out.println("===== CUSTOMIZE YOUR SANDWICH =====");

        // Display available bread options
        System.out.println("1) White");
        System.out.println("2) Wheat");
        System.out.println("3) Rye");
        System.out.println("4) Wrap");
        System.out.print("Select your bread: ");
    }
}