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

public class EVCharger {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter battery percentage: ");
        int battery = sc.nextInt();

        if (battery < 0 || battery > 100) {
            System.out.println("Invalid battery reading");
        } else if (battery <= 20) {
            System.out.println("Critical Battery: Turbo Fast Charging Activated");
        } else if (battery <= 80) {
            System.out.println("Standard Fast Charging Activated");
        } else if (battery < 100) {
            System.out.println("Trickle Charging Activated to protect battery health");
        } else {
            System.out.println("Battery Full: Auto-Cut Off");
        }
    }
}
