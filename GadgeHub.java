package com.codegnan.assignment18;

import java.util.*;

public class GadgeHub {

    // Static method: compute total price of all items
    static int computeTotalPrice(int[] prices) {
        int total = 0;
        for (int price : prices) {
            if (price >= 0 && price <= 10000) { // validate price
                total += price;
            }
        }
        if (total > 10000) total = 10000; // ensure total ≤ 10000
        return total;
    }

    // Non-static method: update specific item price based on category
    int updateItemPrice(int[] prices, int index, String category) {
        if (index >= 0 && index < prices.length) {
            double updatedPrice = prices[index];

            if (category.equalsIgnoreCase("electronics")) {
                updatedPrice *= 1.1; // increase by 10%
            } else if (category.equalsIgnoreCase("appliances")) {
                updatedPrice *= 1.2; // increase by 20%
            }

            if (updatedPrice > 10000) {
                updatedPrice = 10000; // cap at 10000
            }

            prices[index] = (int) Math.floor(updatedPrice); // round down
            return prices[index];
        }
        return -1; // invalid index
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();              // number of items
        int[] prices = new int[n];
        for (int i = 0; i < n; i++) {
            prices[i] = sc.nextInt();      // read item prices
        }

        int index = sc.nextInt();          // index to update
        String category = sc.next();       // category ("electronics" or "appliances")

        // Static method call
        int total = computeTotalPrice(prices);

        // Non-static method call
        GadgeHub shop = new GadgeHub();
        int updatedPrice = shop.updateItemPrice(prices, index, category);

        // Output results
        System.out.println(total + " " + updatedPrice);

        sc.close();
    }
}
