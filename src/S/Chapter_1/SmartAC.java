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

public class SmartAC {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Is anyone in the room (true/false): ");
        boolean personPresent = sc.nextBoolean();
        System.out.print("Enter room temperature (C): ");
        int temp = sc.nextInt();

        if (!personPresent) {
            System.out.println("Room empty: AC turned OFF automatically");
        } else if (temp >= 30) {
            System.out.println("Turbo Cooling Mode at 18C");
        } else if (temp >= 24) {
            System.out.println("Eco Comfort Mode at 24C");
        } else {
            System.out.println("Fan Only Mode");
        }
    }
}

