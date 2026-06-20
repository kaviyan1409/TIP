package com.example.tip;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ItineraryPlanner {
    private static class Destination {
        String city;
        LocalDate date;
        Destination(String city, LocalDate date) {
            this.city = city;
            this.date = date;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to Travel Itinerary Planner!");
        System.out.print("Enter number of destinations: ");
        int count = Integer.parseInt(scanner.nextLine().trim());
        List<Destination> itinerary = new ArrayList<>();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        for (int i = 0; i < count; i++) {
            System.out.print("Enter city name for destination " + (i + 1) + ": ");
            String city = scanner.nextLine().trim();
            System.out.print("Enter travel date (YYYY-MM-DD) for " + city + ": ");
            String dateStr = scanner.nextLine().trim();
            LocalDate date = LocalDate.parse(dateStr, formatter);
            itinerary.add(new Destination(city, date));
        }
        System.out.println("\nYour Trip Itinerary:");
        itinerary.sort((a, b) -> a.date.compareTo(b.date));
        for (Destination d : itinerary) {
            System.out.println(d.date.format(formatter) + " - " + d.city);
        }
        scanner.close();
    }
}
