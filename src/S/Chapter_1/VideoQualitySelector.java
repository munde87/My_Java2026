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

public class VideoQualitySelector {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter internet speed in Mbps: ");
        int speed = sc.nextInt();
        System.out.print("Is Premium 4K plan active (true/false): ");
        boolean isPremium = sc.nextBoolean();

        if (speed < 2) {
            System.out.println("Playing in 360p (Data Saver)");
        } else if (speed < 10) {
            System.out.println("Playing in 720p HD");
        } else if (speed >= 25 && isPremium) {
            System.out.println("Playing in 4K Ultra HD");
        } else {
            System.out.println("Playing in 1080p Full HD");
        }
    }
}
