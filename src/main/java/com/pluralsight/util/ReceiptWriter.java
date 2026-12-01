package com.pluralsight.util;

import com.pluralsight.models.Order;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import com.pluralsight.models.Drink;
import com.pluralsight.models.Chips;
import com.pluralsight.models.Sandwich;
import java.io.File;
import com.pluralsight.models.OrderItem;

public class ReceiptWriter {
    // Generate a receipt filename using the current date and time
    public static boolean saveReceipt(Order order) {
        LocalDateTime now = LocalDateTime.now();

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");

        String fileName = now.format(formatter) + ".txt";

        String filePath = "src/main/resources/receipts/" + fileName;

        // Create the receipts folder if it does not exist
        File folder = new File("src/main/resources/receipts");

        if (!folder.exists()) {
            folder.mkdirs();
        }

        // Create the receipt file and write the order information
        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter(filePath));

            writer.write("===== YUMMY DELI RECEIPT =====");
            writer.newLine();

            // Format the date and time for the customer receipt
            DateTimeFormatter receiptFormatter =
                    DateTimeFormatter.ofPattern("MM/dd/yyyy hh:mm a");

            writer.write("Date: " + now.format(receiptFormatter));
            writer.newLine();

            writer.write("------------------------------");
            writer.newLine();

            // Write all sandwiches and their ingredients
            // Write items in the order the customer added them
            for (OrderItem item : order.getItems()) {
                if (item instanceof Sandwich) {
                    Sandwich sandwich = (Sandwich) item;

                    writer.write("Sandwich: " + sandwich.getSize() + " inches");
                    writer.newLine();

                    writer.write("Bread: " + sandwich.getBreadType());
                    writer.newLine();

                    writer.write("Toasted: " + (sandwich.isToasted() ? "Yes" : "No"));
                    writer.newLine();

                    writer.write("Meats: " + sandwich.getMeats());
                    writer.newLine();

                    writer.write("Extra Meats: " + sandwich.getExtraMeats());
                    writer.newLine();

                    writer.write("Cheeses: " + sandwich.getCheeses());
                    writer.newLine();

                    writer.write("Extra Cheeses: " + sandwich.getExtraCheeses());
                    writer.newLine();

                    writer.write("Regular Toppings: " + sandwich.getRegularToppings());
                    writer.newLine();

                    writer.write("Sauces: " + sandwich.getSauces());
                    writer.newLine();

                    writer.write("Sides: " + sandwich.getSides());
                    writer.newLine();

                    writer.write(String.format("Price: $%.2f", sandwich.getPrice()));
                    writer.newLine();
                    writer.newLine();
                }
                // Write drink details
                else if (item instanceof Drink) {
                    Drink drink = (Drink) item;

                    writer.write("Drink: " + drink.getSize() + " " + drink.getFlavor());
                    writer.newLine();
                    writer.write(String.format("Price: $%.2f", drink.getPrice()));
                    writer.newLine();
                    writer.newLine();
                }

                // Write chips details
                else if (item instanceof Chips) {
                    Chips chips = (Chips) item;
                    writer.write("Chips: " + chips.getType());
                    writer.newLine();
                    writer.write(String.format("Price: $%.2f", chips.getPrice()));
                    writer.newLine();
                    writer.newLine();
                }
            }
            writer.write(String.format("Total: $%.2f", order.getTotal()));
            writer.newLine();

            writer.close();

            System.out.println("Receipt saved successfully!");
            return true;

        } catch (IOException e) {
            System.out.println("Error saving receipt.");
            return false;
        }
    }
}