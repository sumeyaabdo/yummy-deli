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
    }
}