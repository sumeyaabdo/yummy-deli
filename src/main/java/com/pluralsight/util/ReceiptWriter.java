package com.pluralsight.util;

import com.pluralsight.models.Order;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ReceiptWriter {
    // Generate a receipt filename using the current date and time
    public static void saveReceipt(Order order) {
        LocalDateTime now = LocalDateTime.now();

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");

        String fileName = now.format(formatter) + ".txt";

        String filePath = "src/main/resources/receipts/" + fileName;

        // Create the receipt file and write the order information
        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter(filePath));

            writer.write("===== YUMMY DELI RECEIPT =====");
            writer.newLine();

            writer.write("Date: " + now);
            writer.newLine();

            writer.write("------------------------------");
            writer.newLine();

            writer.write(String.format("Total: $%.2f", order.getTotal()));
            writer.newLine();

            writer.close();

            System.out.println("Receipt saved successfully!");

        } catch (IOException e) {
            System.out.println("Error saving receipt.");
        }
    }
}