package com.pluralsight.ui;

import com.pluralsight.models.Order;
import com.pluralsight.models.Sandwich;
import com.pluralsight.models.Drink;
import com.pluralsight.models.Chips;
import com.pluralsight.util.ReceiptWriter;
import com.pluralsight.models.BLT;
import com.pluralsight.models.PhillyCheeseSteak;

import java.util.Scanner;

public class UserInterface {

    // Scanner to read customer input
    private Scanner scanner;

    // Colors for the Yummy Deli menu
    private static final String RED = "\u001B[31m";
    private static final String YELLOW = "\u001B[33m";
    private static final String GREEN = "\u001B[32m";
    private static final String RESET = "\u001B[0m";

    // Initialize Scanner when the user interface is created
    public UserInterface() {
        this.scanner = new Scanner(System.in);
    }

    // Display the home menu until the customer chooses to exit
    public void display() {
        boolean running = true;

        while (running) {
            System.out.println(RED + "==========================" + RESET);
            System.out.println(YELLOW + "   Welcome to Yummy Deli!" + RESET);
            System.out.println(RED + "==========================" + RESET);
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
                    System.out.println(GREEN + "Thank you for visiting Yummy Deli!" + RESET);
                    running = false;
                    break;

                default:
                    System.out.println(RED + "Invalid option. Please try again." + RESET);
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
            System.out.println();
            System.out.println(RED + "==========================" + RESET);
            System.out.println(YELLOW + "       ORDER MENU" + RESET);
            System.out.println(RED + "==========================" + RESET);
            System.out.println("1) Add Sandwich");
            System.out.println("2) Add Drink");
            System.out.println("3) Add Chips");
            System.out.println("4) Checkout");
            System.out.println("5) Add Signature Sandwich");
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

                case "5":
                    addSignatureSandwich(order);
                    break;

                case "0":
                    System.out.println(RED + "Order canceled." + RESET);
                    ordering = false;
                    break;

                default:
                    System.out.println(RED + "Invalid option. Please try again." + RESET);
            }
        }
    }

    // Allow customers to choose a signature sandwich
    public void addSignatureSandwich(Order order) {

        System.out.println(YELLOW + "\n===== SIGNATURE SANDWICHES =====" + RESET);
        System.out.println("1) BLT - $10.50");
        System.out.println("2) Philly Cheese Steak - $10.50");
        System.out.println("0) Back to Order Menu");
        System.out.print("Select your sandwich: ");

        String choice = scanner.nextLine();

        // Create a sandwich based on the customer's choice
        Sandwich sandwich;

        switch (choice) {
            case "1":
                sandwich = new BLT();
                break;

            case "2":
                sandwich = new PhillyCheeseSteak();
                break;

            case "0":
                return;

            default:
                System.out.println(RED + "Invalid option." + RESET);
                return;
        }

// Display the signature sandwich details
        sandwich.displayDetails();

        // Allow customers to customize their signature sandwich
        boolean customizing = true;

        while (customizing) {
            System.out.println(YELLOW + "\n===== CUSTOMIZE SANDWICH =====" + RESET);
            System.out.println("1) Add Toppings");
            System.out.println("2) Remove Toppings");
            System.out.println("3) View Sandwich");
            System.out.println("0) Finish Customization");
            System.out.print("Select an option: ");

            String customizeChoice = scanner.nextLine();

            // Handle the customer's customization choice
            switch (customizeChoice) {
                case "1":
                    addSignatureToppings(sandwich);
                    break;

                case "2":
                    removeSignatureToppings(sandwich);
                    break;

                case "3":
                    sandwich.displayDetails();
                    break;

                case "0":
                    customizing = false;
                    break;

                default:
                    System.out.println(RED + "Invalid option." + RESET);
            }
        }
        // Add the completed signature sandwich to the order
        order.addSandwich(sandwich);

// Display the final sandwich details
        System.out.println(YELLOW + "\n===== YOUR SIGNATURE SANDWICH =====" + RESET);
        sandwich.displayDetails();
        System.out.println(GREEN + "Signature sandwich added successfully!" + RESET);
    }

    // Allow the customer to customize a sandwich
    public void addSandwich(Order order) {
        System.out.println();
        System.out.println(YELLOW + "===== CUSTOMIZE YOUR SANDWICH =====" + RESET);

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
                System.out.println(RED + "Invalid bread selection. Please try again." + RESET);
                return;
        }

        System.out.println(GREEN + "Selected bread: " + breadType + RESET);

        // Display available sandwich sizes
        System.out.println(YELLOW + "\n===== SANDWICH SIZE =====" + RESET);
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
                System.out.println(RED + "Invalid size selection. Please try again." + RESET);
                return;
        }

        System.out.println(GREEN + "Selected size: " + size + " inches" + RESET);

        // Ask if the customer wants the sandwich toasted
        System.out.print("Would you like your sandwich toasted? (Y/N): ");
        String toastedChoice = scanner.nextLine();
        boolean toasted;

        if (toastedChoice.equalsIgnoreCase("Y")) {
            toasted = true;
        } else if (toastedChoice.equalsIgnoreCase("N")) {
            toasted = false;
        } else {
            System.out.println(RED + "Invalid selection. Please try again." + RESET);
            return;
        }

        // Create a sandwich using the customer's selections
        Sandwich sandwich = new Sandwich(breadType, size, toasted);

// Allow the customer to select toppings
        addSignatureToppings(sandwich);

// Add the completed sandwich to the current order
        order.addSandwich(sandwich);

// Display the customized sandwich details
        System.out.println(YELLOW + "\n===== YOUR SANDWICH =====" + RESET);
        sandwich.displayDetails();
        System.out.println(GREEN + "Sandwich added successfully!" + RESET);
    }

    // Reuse topping selections for custom and signature sandwiches
    public void addSignatureToppings(Sandwich sandwich) {

        // Allow customers to select multiple meats
        boolean selectingMeat = true;

        while (selectingMeat) {
            System.out.println(YELLOW + "\n===== MEAT OPTIONS =====" + RESET);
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
                    System.out.println(RED + "Invalid option. Please try again." + RESET);
            }
        }
        // Allow customers to select multiple cheeses
        boolean selectingCheese = true;

        while (selectingCheese) {
            System.out.println(YELLOW + "\n===== CHEESE OPTIONS =====" + RESET);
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
                    System.out.println(RED + "Invalid option. Please try again." + RESET);
            }
        }

        // Allow customers to select regular toppings
        boolean selectingToppings = true;

        while (selectingToppings) {
            System.out.println(YELLOW + "\n===== REGULAR TOPPINGS (FREE) =====" + RESET);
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
                    System.out.println(RED + "Invalid option. Please try again." + RESET);
            }
        }

        // Allow customers to select their preferred sauces
        boolean selectingSauce = true;

        while (selectingSauce) {
            System.out.println(YELLOW + "\n===== SAUCE OPTIONS (FREE) =====" + RESET);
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
                    System.out.println(RED + "Invalid option. Please try again." + RESET);
            }
        }

        // Allow customers to select free sides
        boolean selectingSides = true;

        while (selectingSides) {
            System.out.println(YELLOW + "\n===== SIDE OPTIONS (FREE) =====" + RESET);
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
                    System.out.println(RED + "Invalid option. Please try again." + RESET);
            }
        }

    }

    // Allow customers to remove existing toppings
    public void removeSignatureToppings(Sandwich sandwich) {

        // Show the current sandwich ingredients
        sandwich.displayDetails();

        System.out.println(YELLOW + "\n===== REMOVE TOPPINGS =====" + RESET);
        System.out.println("1) Remove Meat");
        System.out.println("2) Remove Cheese");
        System.out.println("3) Remove Regular Topping");
        System.out.println("4) Remove Sauce");
        System.out.println("5) Remove Side");
        System.out.println("0) Back");
        System.out.print("Select an option: ");

        String choice = scanner.nextLine();

        // Remove the ingredient selected by the customer
        switch (choice) {
            case "1":
                System.out.print("Enter meat to remove: ");
                sandwich.removeMeat(scanner.nextLine());
                break;

            case "2":
                System.out.print("Enter cheese to remove: ");
                sandwich.removeCheese(scanner.nextLine());
                break;

            case "3":
                System.out.print("Enter topping to remove: ");
                sandwich.removeRegularTopping(scanner.nextLine());
                break;

            case "4":
                System.out.print("Enter sauce to remove: ");
                sandwich.removeSauce(scanner.nextLine());
                break;

            case "5":
                System.out.print("Enter side to remove: ");
                sandwich.removeSide(scanner.nextLine());
                break;

            case "0":
                return;

            default:
                System.out.println(RED + "Invalid option." + RESET);
                return;
        }

// Display the updated sandwich
        System.out.println(YELLOW + "\n===== UPDATED SANDWICH =====" + RESET);
        sandwich.displayDetails();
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
                System.out.println(RED + "Invalid option. Please enter Y or N." + RESET);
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
                System.out.println(RED + "Invalid option. Please enter Y or N." + RESET);
            }
        }
    }

    // Allow the customer to select a drink
    public void addDrink(Order order) {
        System.out.println(YELLOW + "\n===== DRINK OPTIONS =====" + RESET);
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
                System.out.println(RED + "Invalid size selection. Please try again." + RESET);
                return;
        }

        System.out.println(GREEN + "Selected size: " + size + RESET);

        // Display available drink flavors
        System.out.println(YELLOW + "\n===== DRINK FLAVORS =====" + RESET);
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
                System.out.println(RED + "Invalid flavor selection. Please try again." + RESET);
                return;
        }

        System.out.println(GREEN + "Selected flavor: " + flavor + RESET);

        // Create a drink using the selected size and flavor
        Drink drink = new Drink(size, flavor);

        // Add the drink to the customer's order
        order.addDrink(drink);

        // Display the drink details
        System.out.println(YELLOW + "\n===== YOUR DRINK =====" + RESET);
        drink.displayDetails();
        System.out.println(GREEN + "Drink added successfully!" + RESET);
    }

    // Display available chip options
    public void addChips(Order order) {
        System.out.println(YELLOW + "\n===== CHIPS OPTIONS =====" + RESET);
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
                System.out.println(RED + "Invalid chip selection. Please try again." + RESET);
                return;
        }

        System.out.println(GREEN + "Selected chips: " + type + RESET);

        // Create a Chips object using the selected type
        Chips chips = new Chips(type);

        // Add chips to the customer's order
        order.addChips(chips);

        // Display the chips details
        System.out.println(YELLOW + "\n===== YOUR CHIPS =====" + RESET);
        chips.displayDetails();
        System.out.println(GREEN + "Chips added successfully!" + RESET);
    }

    // Display the customer's order summary
    public boolean checkout(Order order) {
        // Prevent checkout if the order is empty
        if (order.getItems().isEmpty()) {
            System.out.println(RED + "Your order is empty. Please add an item first." + RESET);
            return false;
        }
        System.out.println(YELLOW + "\n===== CHECKOUT =====" + RESET);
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
                    System.out.println(GREEN + "Order confirmed!" + RESET);
                    return true;
                }

                System.out.println(RED + "Please try checking out again." + RESET);
                return false;
            case "0":
                System.out.println(RED + "Order canceled." + RESET);
                return true;
            default:
                System.out.println(RED + "Invalid option. Please try again." + RESET);
                return false;
        }
    }
}