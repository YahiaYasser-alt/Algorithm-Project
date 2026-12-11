/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package project_algorithm_task01;

/**
 *
 * @author ahmed
 */
import java.util.*;

public class Main {

    public static void main(String[] args) {
        String[] tests = {"H", "HT", "HH", "HHH", "THT", "HHHTT", "THHTHH", "TTT"};
        for (String t : tests) {
            char[] coins = t.toCharArray();
            CoinRemoval.Result r = CoinRemoval.removeCoins(coins.length, coins);
            System.out.println(t + " -> possible=" + r.possible
                    + ", flips=" + Arrays.toString(r.flips)
                    + (r.possible ? ", valid=" + CoinRemoval.verify(coins, r.flips) : ""));
        }
    }
}