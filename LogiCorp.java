package com.codegnan.assignment18;

import java.util.*;

public class LogiCorp {

    // 🔹 User-defined static method to compute total weight
    static int computeTotalWeight(int[] weights) {
        int total = 0;
        for (int w : weights) {
            if (w >= 0 && w <= 10000) {  // validate weight
                total += w;
            }
        }
        if (total > 10000) total = 10000; // ensure total ≤ 10000
        return total;
    }

    // 🔹 User-defined non-static method to adjust a specific package’s weight
    int adjustPackageWeight(int[] weights, int index, String type) {
        if (index >= 0 && index < weights.length) {
            double newWeight = weights[index];

            if (type.equalsIgnoreCase("standard")) {
                newWeight *= 1.5;  // multiply by 1.5
            } else if (type.equalsIgnoreCase("heavy")) {
                newWeight *= 2;    // multiply by 2
            }

            if (newWeight > 10000) {
                newWeight = 10000;  // cap at 10000
            }

            weights[index] = (int) Math.floor(newWeight); // round down
            return weights[index];
        }
        return -1; // invalid index
    }

    // 🔹 Main method
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();               // number of packages
        int[] weights = new int[n];
        for (int i = 0; i < n; i++) {
            weights[i] = sc.nextInt();
        }

        int index = sc.nextInt();           // package to adjust
        String type = sc.next();            // "standard" or "heavy"

        // Call static method
        int totalWeight = computeTotalWeight(weights);

        // Call non-static method
        LogiCorp obj = new LogiCorp();
        int updatedWeight = obj.adjustPackageWeight(weights, index, type);

        // Output results
        System.out.println(totalWeight + " " + updatedWeight);

        sc.close();
    }
}
