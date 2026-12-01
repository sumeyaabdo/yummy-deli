package com.pluralsight.ui;
import com.pluralsight.models.Order;
import com.pluralsight.models.Sandwich;
import com.pluralsight.models.Drink;
import com.pluralsight.models.Chips;
import com.pluralsight.util.ReceiptWriter;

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
                    addDrink(order);
                    break;

                case "3":
                    addChips(order);
                    break;

                case "4":
                    if (checkout(order)) {
                        ordering = false;
                    }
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

        // Read the customer's bread selection
        String breadChoice = scanner.nextLine();
        String breadType;

        switch (breadChoice) {
            case "1":
                breadType = "White";
                break;

            case "2":
                breadType = "Wheat";
                break;

            case "3":
                breadType = "Rye";
                break;

            case "4":
                breadType = "Wrap";
                break;

            default:
                System.out.println("Invalid bread selection. Please try again.");
                return;
        }

// Display the selected bread
        System.out.println("Selected bread: " + breadType);

        // Display available sandwich sizes
        System.out.println("1) 4 inches - $5.50");
        System.out.println("2) 8 inches - $7.00");
        System.out.println("3) 12 inches - $8.50");
        System.out.print("Select your sandwich size: ");

// Read and validate the selected size
        String sizeChoice = scanner.nextLine();
        int size;

        switch (sizeChoice) {
            case "1":
                size = 4;
                break;

            case "2":
                size = 8;
                break;

            case "3":
                size = 12;
                break;

            default:
                System.out.println("Invalid size selection. Please try again.");
                return;
        }

// Display the selected sandwich size
        System.out.println("Selected size: " + size + " inches");

        // Ask if the customer wants the sandwich toasted
        System.out.print("Would you like your sandwich toasted? (Y/N): ");
        String toastedChoice = scanner.nextLine();
        boolean toasted;

        if (toastedChoice.equalsIgnoreCase("Y")) {
            toasted = true;
        } else if (toastedChoice.equalsIgnoreCase("N")) {
            toasted = false;
        } else {
            System.out.println("Invalid selection. Please try again.");
            return;
        }

// Create a sandwich using the customer's selections
        Sandwich sandwich = new Sandwich(breadType, size, toasted);

        // Allow customers to select multiple meats
        boolean selectingMeat = true;

        while (selectingMeat) {
            System.out.println("\n===== MEAT OPTIONS =====");
            System.out.println("1) Steak");
            System.out.println("2) Ham");
            System.out.println("3) Salami");
            System.out.println("4) Roast Beef");
            System.out.println("5) Chicken");
            System.out.println("6) Bacon");
            System.out.println("0) Done selecting meat");
            System.out.print("Select your meat: ");

            String meatChoice = scanner.nextLine();

            // Add the selected meat to the sandwich
            switch (meatChoice) {
                case "1":
                    sandwich.addMeat("Steak");
                    askExtraMeat(sandwich, "Steak");
                    break;
                case "2":
                    sandwich.addMeat("Ham");
                    askExtraMeat(sandwich, "Ham");
                    break;
                case "3":
                    sandwich.addMeat("Salami");
                    askExtraMeat(sandwich, "Salami");
                    break;
                case "4":
                    sandwich.addMeat("Roast Beef");
                    askExtraMeat(sandwich, "Roast Beef");
                    break;
                case "5":
                    sandwich.addMeat("Chicken");
                    askExtraMeat(sandwich, "Chicken");
                    break;
                case "6":
                    sandwich.addMeat("Bacon");
                    askExtraMeat(sandwich, "Bacon");
                    break;
                case "0":
                    selectingMeat = false;
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
        // Allow customers to select multiple cheeses
        boolean selectingCheese = true;

        while (selectingCheese) {
            System.out.println("\n===== CHEESE OPTIONS =====");
            System.out.println("1) American");
            System.out.println("2) Provolone");
            System.out.println("3) Cheddar");
            System.out.println("4) Swiss");
            System.out.println("0) Done selecting cheese");
            System.out.print("Select your cheese: ");

            String cheeseChoice = scanner.nextLine();

            // Add the selected cheese to the sandwich
            switch (cheeseChoice) {
                case "1":
                    sandwich.addCheese("American");
                    askExtraCheese(sandwich, "American");
                    break;
                case "2":
                    sandwich.addCheese("Provolone");
                    askExtraCheese(sandwich, "Provolone");
                    break;
                case "3":
                    sandwich.addCheese("Cheddar");
                    askExtraCheese(sandwich, "Cheddar");
                    break;
                case "4":
                    sandwich.addCheese("Swiss");
                    askExtraCheese(sandwich, "Swiss");
                    break;
                case "0":
                    selectingCheese = false;
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }

        // Allow customers to select regular toppings
        boolean selectingToppings = true;

        while (selectingToppings) {
            System.out.println("\n===== REGULAR TOPPINGS (FREE) =====");
            System.out.println("1) Lettuce");
            System.out.println("2) Peppers");
            System.out.println("3) Onions");
            System.out.println("4) Tomatoes");
            System.out.println("5) Jalapeños");
            System.out.println("6) Cucumbers");
            System.out.println("7) Pickles");
            System.out.println("8) Guacamole");
            System.out.println("9) Mushrooms");
            System.out.println("0) Done selecting toppings");
            System.out.print("Select your topping: ");

            String toppingChoice = scanner.nextLine();

            switch (toppingChoice) {
                case "1":
                    sandwich.addRegularTopping("Lettuce");
                    break;
                case "2":
                    sandwich.addRegularTopping("Peppers");
                    break;
                case "3":
                    sandwich.addRegularTopping("Onions");
                    break;
                case "4":
                    sandwich.addRegularTopping("Tomatoes");
                    break;
                case "5":
                    sandwich.addRegularTopping("Jalapeños");
                    break;
                case "6":
                    sandwich.addRegularTopping("Cucumbers");
                    break;
                case "7":
                    sandwich.addRegularTopping("Pickles");
                    break;
                case "8":
                    sandwich.addRegularTopping("Guacamole");
                    break;
                case "9":
                    sandwich.addRegularTopping("Mushrooms");
                    break;
                case "0":
                    selectingToppings = false;
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }

        // Allow customers to select their preferred sauces
        boolean selectingSauce = true;

        while (selectingSauce) {
            System.out.println("\n===== SAUCE OPTIONS (FREE) =====");
            System.out.println("1) Mayo");
            System.out.println("2) Mustard");
            System.out.println("3) Ketchup");
            System.out.println("4) Italian");
            System.out.println("5) Thousand Island");
            System.out.println("6) Vinaigrette");
            System.out.println("0) Done selecting sauces");
            System.out.print("Select your sauce: ");

            String sauceChoice = scanner.nextLine();

            switch (sauceChoice) {
                case "1":
                    sandwich.addSauce("Mayo");
                    break;
                case "2":
                    sandwich.addSauce("Mustard");
                    break;
                case "3":
                    sandwich.addSauce("Ketchup");
                    break;
                case "4":
                    sandwich.addSauce("Italian");
                    break;
                case "5":
                    sandwich.addSauce("Thousand Island");
                    break;
                case "6":
                    sandwich.addSauce("Vinaigrette");
                    break;
                case "0":
                    selectingSauce = false;
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }

        // Allow customers to select free sides
        boolean selectingSides = true;

        while (selectingSides) {
            System.out.println("\n===== SIDE OPTIONS (FREE) =====");
            System.out.println("1) Au Jus");
            System.out.println("2) Sauce");
            System.out.println("0) Done selecting sides");
            System.out.print("Select your side: ");

            String sideChoice = scanner.nextLine();

            switch (sideChoice) {
                case "1":
                    sandwich.addSide("Au Jus");
                    break;
                case "2":
                    sandwich.addSide("Sauce");
                    break;
                case "0":
                    selectingSides = false;
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }

        // Add the completed sandwich to the current order
        order.addSandwich(sandwich);

        // Display the customized sandwich details
        System.out.println("\n===== YOUR SANDWICH =====");
        sandwich.displayDetails();
        System.out.println("Sandwich added successfully!");
    }

    // Ask if the customer wants an extra portion of meat
    public void askExtraMeat(Sandwich sandwich, String meat) {
        while (true) {
            System.out.print("Would you like extra " + meat + "? (Y/N): ");
            String choice = scanner.nextLine();

            if (choice.equalsIgnoreCase("Y")) {
                sandwich.addExtraMeat(meat);
                break;
            } else if (choice.equalsIgnoreCase("N")) {
                break;
            } else {
                System.out.println("Invalid option. Please enter Y or N.");
            }
        }
    }

    // Ask if the customer wants an extra portion of cheese
    public void askExtraCheese(Sandwich sandwich, String cheese) {
        while (true) {
            System.out.print("Would you like extra " + cheese + "? (Y/N): ");
            String choice = scanner.nextLine();

            if (choice.equalsIgnoreCase("Y")) {
                sandwich.addExtraCheese(cheese);
                break;
            } else if (choice.equalsIgnoreCase("N")) {
                break;
            } else {
                System.out.println("Invalid option. Please enter Y or N.");
            }
        }
    }

    // Allow the customer to select a drink
    public void addDrink(Order order) {
        System.out.println("\n===== DRINK OPTIONS =====");
        System.out.println("1) Small - $2.00");
        System.out.println("2) Medium - $2.50");
        System.out.println("3) Large - $3.00");
        System.out.print("Select your drink size: ");

        // Read and validate the customer's drink size
        String sizeChoice = scanner.nextLine();
        String size;

        switch (sizeChoice) {
            case "1":
                size = "Small";
                break;
            case "2":
                size = "Medium";
                break;
            case "3":
                size = "Large";
                break;
            default:
                System.out.println("Invalid size selection. Please try again.");
                return;
        }

// Display the selected drink size
        System.out.println("Selected size: " + size);

        // Display available drink flavors
        System.out.println("\n===== DRINK FLAVORS =====");
        System.out.println("1) Coke");
        System.out.println("2) Sprite");
        System.out.println("3) Fanta");
        System.out.println("4) Dr Pepper");
        System.out.println("5) Water");
        System.out.print("Select your drink flavor: ");

        String flavorChoice = scanner.nextLine();
        String flavor;

// Validate the selected flavor
        switch (flavorChoice) {
            case "1":
                flavor = "Coke";
                break;
            case "2":
                flavor = "Sprite";
                break;
            case "3":
                flavor = "Fanta";
                break;
            case "4":
                flavor = "Dr Pepper";
                break;
            case "5":
                flavor = "Water";
                break;
            default:
                System.out.println("Invalid flavor selection. Please try again.");
                return;
        }

        System.out.println("Selected flavor: " + flavor);

        // Create a drink using the selected size and flavor
        Drink drink = new Drink(size, flavor);

// Add the drink to the customer's order
        order.addDrink(drink);

// Display the drink details
        System.out.println("\n===== YOUR DRINK =====");
        drink.displayDetails();
        System.out.println("Drink added successfully!");
    }

    // Display available chip options
    public void addChips(Order order) {
        System.out.println("\n===== CHIPS OPTIONS =====");
        System.out.println("All chips cost $1.50");
        System.out.println("1) Doritos");
        System.out.println("2) Lay's");
        System.out.println("3) Cheetos");
        System.out.println("4) Pringles");
        System.out.println("5) Sun Chips");
        System.out.print("Select your chips: ");
        // Read and validate the customer's chip selection
        String chipChoice = scanner.nextLine();
        String type;

        switch (chipChoice) {
            case "1":
                type = "Doritos";
                break;
            case "2":
                type = "Lay's";
                break;
            case "3":
                type = "Cheetos";
                break;
            case "4":
                type = "Pringles";
                break;
            case "5":
                type = "Sun Chips";
                break;
            default:
                System.out.println("Invalid chip selection. Please try again.");
                return;
        }

// Display the selected chips
        System.out.println("Selected chips: " + type);

        // Create a Chips object using the selected type
        Chips chips = new Chips(type);

// Add chips to the customer's order
        order.addChips(chips);

// Display the chips details
        System.out.println("\n===== YOUR CHIPS =====");
        chips.displayDetails();
        System.out.println("Chips added successfully!");
    }

    // Display the customer's order summary
    public boolean checkout(Order order) {
        // Prevent checkout if the order is empty
        if (order.getSandwiches().isEmpty() &&
                order.getDrinks().isEmpty() &&
                order.getChips().isEmpty()) {
            System.out.println("Your order is empty. Please add an item first.");
            return false;
        }
        System.out.println("\n===== CHECKOUT =====");
        order.displayDetails();
        // Ask the customer to confirm or cancel the order
        System.out.println("\n1) Confirm Order");
        System.out.println("0) Cancel Order");
        System.out.print("Please select an option: ");

        String choice = scanner.nextLine();

        // Determine whether the order is finished
        switch (choice) {
            case "1":
                // Confirm the order only if the receipt is saved
                if (ReceiptWriter.saveReceipt(order)) {
                    System.out.println("Order confirmed!");
                    return true;
                }

                System.out.println("Please try checking out again.");
                return false;
            case "0":
                System.out.println("Order canceled.");
                return true;
            default:
                System.out.println("Invalid option. Please try again.");
                return false;
        }
    }
}