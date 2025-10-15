package com.pluralsight;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;
public class AiBed {

    public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);

            System.out.println("Welcome to Bedtime Stories!");
            System.out.println("Please choose a story:");
            System.out.println("1. Goldilocks ");
            System.out.println("2. horror");
            System.out.println("3. little lamb");
            System.out.print("Enter your choice (1-3): ");

            int choice = scanner.nextInt();
            String filename = "";

            switch (choice) {
                case 1 -> filename = "Goldilock";
                case 2 -> filename = "horror";
                case 3 -> filename = "little lamb";
                default -> {
                    System.out.println("Invalid choice.");
                    return;
                }
            }

            System.out.println("\n--- Story Time ---\n");
            displayStory(filename);
        }

        private static void displayStory(String filename) {
            try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    System.out.println(line);
                }
            } catch (IOException e) {
                System.out.println("Error reading story: " + e.getMessage());
            }
        }
    }


