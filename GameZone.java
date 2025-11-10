package com.codegnan.assignment18;

import java.util.*;

public class GameZone {

    // Static method to compute total points across all players
    static int computeTotalPoints(int totalGames) {
        int points = 0;
        if (totalGames > 0) {
            points = totalGames * 10;
            if (points > 10000) points = 10000; // validation: max 10000
        }
        return points;
    }

    // Non-static method to calculate points for a specific game type
    int calculateGamePoints(int games, String gameType) {
        int points = 0;
        if (games > 0) {
            if (gameType.equalsIgnoreCase("puzzle")) {
                points = games * 15;
            } else if (gameType.equalsIgnoreCase("action")) {
                points = games * 20;
            }
            if (points > 10000) points = 10000; // validation: max 10000
        }
        return points;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int totalGames = sc.nextInt(); // games for static method
        int games = sc.nextInt();      // games for instance method
        String gameType = sc.next();   // "puzzle" or "action"

        // Static method call
        int staticPoints = computeTotalPoints(totalGames);

        // Non-static method call
        GameZone player = new GameZone();
        int instancePoints = player.calculateGamePoints(games, gameType);

        // Output
        System.out.println(staticPoints + " " + instancePoints);

        sc.close();
    }
}
