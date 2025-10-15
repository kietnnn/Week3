package com.pluralsight;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;
import java.util.Scanner;

public class BedtimeStories {


    public static void main(String[] args) {
//       try {
           Scanner scanner = new Scanner(System.in);
           System.out.println("Select your story(1-3)");
           System.out.println("""
                   1. horror
                   2. Goldilock
                   3. little lamb""");

           int choice = scanner.nextInt();
           String filename = "";

           switch (choice) {
               case 1:
                   filename = "horror";
               case 2:
                   filename = "Goldilock";
               case 3:
                   filename = "little lamb";
               default:
                   System.out.println("Invalid choice");
                   return;
           }




       }
    }






