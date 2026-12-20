/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package S.Chapter_1;

/**
 *
 * @author Dell
 */
import java.util.Scanner;

public class SquadSelection {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Batting Average: ");
        double batAvg = sc.nextDouble();

        System.out.print("Enter Strike Rate: ");
        double sr = sc.nextDouble();

        System.out.print("Enter Wickets Taken: ");
        int wickets = sc.nextInt();

        System.out.print("Enter Bowling Economy: ");
        double economy = sc.nextDouble();

        boolean isGoodBatter = (batAvg >= 35.0 && sr >= 135.0);
        boolean isGoodBowler = (wickets >= 15 && economy <= 7.5);

        if (isGoodBatter && isGoodBowler) {
            System.out.println("Selected as: Star All-Rounder");
        } else if (batAvg >= 25.0 && wickets >= 10 && economy <= 8.5) {
            System.out.println("Selected as: Utility All-Rounder");
        } else if (isGoodBatter) {
            System.out.println("Selected as: Specialist Batter");
        } else if (isGoodBowler) {
            System.out.println("Selected as: Specialist Bowler");
        } else {
            System.out.println("Status: Not Selected for the squad.");
        }

        sc.close();
    }
}

