package com.codegnan.assignment18;

import java.util.*;

public class MusicFest {

    // 🔹 User-defined static method to compute total discount
    static int computeTotalDiscount(int[] prices) {
        int sum = 0;
        for (int price : prices) {
            if (price >= 0) {
                sum += price;
            }
        }

        int discount = (int) Math.floor(sum * 0.10); // 10% discount
        if (discount > 1000) discount = 1000; // validation: max 1000
        return discount;
    }

    // 🔹 User-defined non-static method to apply discount to a specific ticket
    int applyTicketDiscount(int[] prices, int index, String ticketType) {
        if (index < 0 || index >= prices.length) {
            return -1; // invalid index
        }

        double discount = 0;
        if (ticketType.equalsIgnoreCase("early")) {
            discount = prices[index] * 0.20; // 20% for early
        } else if (ticketType.equalsIgnoreCase("regular")) {
            discount = prices[index] * 0.05; // 5% for regular
        }

        if (discount > 1000) discount = 1000; // validation: max 1000
        return (int) Math.floor(discount); // round down to nearest integer
    }

    // 🔹 Main method
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt(); // number of tickets
        int[] prices = new int[n];
        for (int i = 0; i < n; i++) {
            prices[i] = sc.nextInt();
        }

        int index = sc.nextInt();        // which ticket to discount
        String ticketType = sc.next();   // "early" or "regular"

        // Call static method
        int totalDiscount = computeTotalDiscount(prices);

        // Call non-static method
        MusicFest fest = new MusicFest();
        int ticketDiscount = fest.applyTicketDiscount(prices, index, ticketType);

        // Output results
        System.out.println(totalDiscount + " " + ticketDiscount);

        sc.close();
    }
}
