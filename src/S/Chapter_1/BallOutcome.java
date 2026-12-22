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

public class BallOutcome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Ball Type (N = Normal, W = Wide, B = No-Ball): ");
        char type = sc.next().toUpperCase().charAt(0);

        System.out.print("Enter Runs run/hit on this ball (0 to 6): ");
        int runs = sc.nextInt();

        if (runs < 0 || runs > 6) {
            System.out.println("Invalid runs entered for a single ball!");
        } else if (type == 'N') {
            if (runs == 6) {
                System.out.println("SIX! Massive hit. Total runs: 6 (Legal delivery)");
            } else if (runs == 4) {
                System.out.println("FOUR! Cracked to the boundary. Total runs: 4 (Legal delivery)");
            } else if (runs == 0) {
                System.out.println("Dot ball. Total runs: 0 (Legal delivery)");
            } else {
                System.out.println("Runs taken: " + runs + " (Legal delivery)");
            }
        } else if (type == 'W') {
            int total = 1 + runs;
            System.out.println("WIDE BALL! Extra ball to be bowled. Total runs added: " + total);
        } else if (type == 'B') {
            int total = 1 + runs;
            System.out.println("NO-BALL! Free Hit next! Total runs added: " + total);
        } else {
            System.out.println("Invalid ball type entered.");
        }

        sc.close();
    }
}

