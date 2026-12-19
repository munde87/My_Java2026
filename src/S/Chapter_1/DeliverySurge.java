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

public class DeliverySurge {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Is it raining (true/false): ");
        boolean isRaining = sc.nextBoolean();
        System.out.print("Enter order amount: ");
        double orderAmount = sc.nextDouble();

        double deliveryFee = 30.0;

        if (orderAmount >= 500 && !isRaining) {
            deliveryFee = 0;
        } else if (isRaining && orderAmount < 500) {
            deliveryFee += 25;
        } else if (isRaining) {
            deliveryFee = 15;
        }

        System.out.println("Final Delivery Fee: Rs. " + deliveryFee);
    }
}

