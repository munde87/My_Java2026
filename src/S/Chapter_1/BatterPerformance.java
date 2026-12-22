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

public class BatterPerformance {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Runs Scored: ");
        int runs = sc.nextInt();

        System.out.print("Enter Balls Faced: ");
        int balls = sc.nextInt();

        if (runs < 0 || balls < 0 || (runs > 0 && balls == 0)) {
            System.out.println("Invalid batting figures!");
        } else {
            // Check Milestone
            if (runs == 0) {
                System.out.println("Result: Out for a Duck!");
            } else if (runs >= 200) {
                System.out.println("Milestone: Double Century!");
            } else if (runs >= 100) {
                System.out.println("Milestone: Century!");
            } else if (runs >= 50) {
                System.out.println("Milestone: Half-Century!");
            } else {
                System.out.println("Innings: " + runs + " runs.");
            }

            // Check Strike Rate (only if balls > 0)
            if (balls > 0) {
                double strikeRate = (runs * 100.0) / balls;
                System.out.printf("Strike Rate: %.2f\n", strikeRate);

                if (strikeRate >= 150.0) {
                    System.out.println("Style: Explosive Knock!");
                } else if (strikeRate >= 100.0) {
                    System.out.println("Style: Good Pace.");
                } else {
                    System.out.println("Style: Anchor Innings.");
                }
            }
        }

        sc.close();
    }
}
