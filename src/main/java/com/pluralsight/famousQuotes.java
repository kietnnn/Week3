package com.pluralsight;

import java.util.Scanner;

public class famousQuotes {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        try {
            String[] quotes = {
                    "1.Ahhhh", "2.HAHAAHA", "3.Hmmm",
                    "4.cough", "5.Hello", "6.Skibidi",
                    "7.One piece", "8.No","9.LOL","10.Yes"
            };
            System.out.print("Pick a quotes (select #1 - #10): ");
            int index = scanner.nextInt();
            index--; // change number from range 1-6 to range 0-5
// as long as the user entered a number in the range
// of 1 to 6, this will work. Otherwise the index
// will be out of range.
            System.out.println(quotes[index]);
        }
        catch (Exception e) {
            System.out.println("Your number was out of range!");
            e.printStackTrace();
        }
        scanner.close();
    }
}
