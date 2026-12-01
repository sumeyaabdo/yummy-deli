package com.pluralsight.ui;

import java.util.Scanner;

public class UserInterface {

    // Scanner to read customer input
    private Scanner scanner;

    // Initialize Scanner when the user interface is created
    public UserInterface() {
        this.scanner = new Scanner(System.in);
    }
}