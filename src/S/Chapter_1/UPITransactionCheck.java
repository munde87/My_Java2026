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

public class UPITransactionCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter transfer amount: ");
        double amount = sc.nextDouble();
        System.out.print("Is new beneficiary (true/false): ");
        boolean isNewUser = sc.nextBoolean();

        if (amount <= 0) {
            System.out.println("Invalid Amount");
        } else if (isNewUser && amount > 5000) {
            System.out.println("Blocked: New beneficiary limit is Rs. 5000 for first 24 hours");
        } else if (amount > 100000) {
            System.out.println("Failed: Exceeds daily UPI limit of Rs. 1,00,000");
        } else {
            System.out.println("Payment Successful");
        }
    }
}
