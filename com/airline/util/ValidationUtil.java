package com.airline.util;

import java.util.InputMismatchException;
import java.util.Scanner;

public class ValidationUtil {

    // Method to get a valid integer
    public static int getValidInt(Scanner sc, String message) {
        int value;
        while (true) {
            try {
                System.out.print(message);
                value = sc.nextInt();
                sc.nextLine(); // consume newline
                if (value < 0) {
                    System.out.println("❌ Value cannot be negative. Try again.");
                    continue;
                }
                return value;
            } catch (InputMismatchException e) {
                System.out.println("❌ Invalid input! Please enter a valid number.");
                sc.nextLine(); // clear invalid input
            }
        }
    }

    // Method to get a valid string (non-empty)
    public static String getValidString(Scanner sc, String message) {
        String input;
        while (true) {
            System.out.print(message);
            input = sc.nextLine().trim();
            if (input.isEmpty()) {
                System.out.println("❌ Input cannot be empty. Try again.");
            } else if (!input.matches("[a-zA-Z ]+")) {
                System.out.println("❌ Input must contain only letters. Try again.");
            } else {
                return input;
            }
        }
    }
}
