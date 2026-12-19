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

public class BaggageCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Is International flight (true/false): ");
        boolean isInternational = sc.nextBoolean();
        System.out.print("Enter bag weight in kg: ");
        double weight = sc.nextDouble();

        double limit = isInternational ? 23.0 : 15.0;

        if (weight <= limit) {
            System.out.println("No extra charge. Have a safe flight!");
        } else {
            double extraKg = weight - limit;
            double charge = extraKg * 500;
            System.out.println("Overweight by " + extraKg + " kg. Pay Rs. " + charge);
        }
    }
}
