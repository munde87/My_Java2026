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

public class MatchmakingLobby {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter player MMR rating: ");
        int mmr = sc.nextInt();

        if (mmr < 1000) {
            System.out.println("Assigned to Bronze Lobby");
        } else if (mmr < 2000) {
            System.out.println("Assigned to Gold Lobby");
        } else if (mmr < 3000) {
            System.out.println("Assigned to Diamond Lobby");
        } else {
            System.out.println("Assigned to Conqueror Pro Lobby");
        }
    }
}

