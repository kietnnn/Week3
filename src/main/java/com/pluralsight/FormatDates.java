package com.pluralsight;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class FormatDates {
    public static void main(String[] args) {
        LocalDate day = LocalDate.now();
        LocalDateTime today = LocalDateTime.now();

       DateTimeFormatter dmy = DateTimeFormatter.ofPattern("dd MM, yyyy");
       String formattedDMY = day.format(dmy);

        DateTimeFormatter ymd = DateTimeFormatter.ofPattern("MMM dd, yyyy ");
        String formattedYMD = day.format(ymd);

        DateTimeFormatter d = DateTimeFormatter.ofPattern("E, MMM dd, yyyy HH:mm:ss");
        String formattedd = today.format(d);

        System.out.println(day);
        System.out.println(formattedDMY);
        System.out.println(formattedYMD);
        System.out.println(formattedd);


    }
}
