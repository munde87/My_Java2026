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

public class CricketMatchResult {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Target Runs: ");
        int target = sc.nextInt();

        System.out.print("Enter Chasing Team Score: ");
        int score = sc.nextInt();

        System.out.print("Enter Wickets Lost (0-10): ");
        int wickets = sc.nextInt();

        if (score < 0 || target <= 0 || wickets < 0 || wickets > 10) {
            System.out.println("Invalid match data entered!");
        } else if (score >= target) {
            int wicketsRemaining = 10 - wickets;
            
            if (wicketsRemaining >= 5) {
                System.out.println("Dominant Victory! Won by " + wicketsRemaining + " wickets.");
            } else if (wicketsRemaining > 0) {
                System.out.println("Close Victory! Won by " + wicketsRemaining + " wickets.");
            } else {
                System.out.println("Invalid state: Cannot win with 10 wickets lost.");
            }
        } else if (score == target - 1 && wickets == 10) {
            System.out.println("Match Tied! Ready for a Super Over.");
        } else {
            int runsShort = target - score;
            System.out.println("Match Lost by " + runsShort + " runs.");
        }

       
    }
}
