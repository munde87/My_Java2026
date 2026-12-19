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

public class CloudStorageTier {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Days since file was last accessed: ");
        int days = sc.nextInt();

        if (days < 0) {
            System.out.println("Invalid days");
        } else if (days <= 30) {
            System.out.println("Keep in Hot Storage (Instant Access)");
        } else if (days <= 90) {
            System.out.println("Move to Cool Storage (Lower Cost)");
        } else {
            System.out.println("Move to Archive Glacier Storage");
        }
    }
}

