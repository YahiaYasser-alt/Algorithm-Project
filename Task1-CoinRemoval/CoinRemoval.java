/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package project_algorithm_task01;

/**
 *
 * @author ahmed
 */
import java.util.*;

public class CoinRemoval {

    // Holds the two outputs: possible and flips
    public static class Result {
        public final boolean possible;
        public final int[] flips;

        public Result(boolean possible, int[] flips) {
            this.possible = possible;
            this.flips = flips;
        }
    }

    // Decides whether the row can be cleared and returns one valid removal order.
    // flips holds the 0-based indices of the removed coins, in removal order.
    public static Result removeCoins(int n, char[] coins) {
        if (n <= 0) return new Result(false, new int[0]);

        // 1. Turn H/T into 1/0
        int[] h = new int[n];
        for (int i = 0; i < n; i++) {
            h[i] = (coins[i] == 'H') ? 1 : 0;
        }

        // 2. Decide the arrows (a[i] = 1 means coin i goes before coin i+1)
        int[] a = new int[Math.max(n - 1, 0)];
        if (n > 1) {
            a[0] = h[0];
            for (int i = 1; i < n - 1; i++) {
                a[i] = a[i - 1] ^ h[i];
            }
        }

        // 3. Check the last coin
        if (n == 1) {
            if (h[0] != 1) return new Result(false, new int[0]);
        } else if ((a[n - 2] ^ h[n - 1]) != 1) {
            return new Result(false, new int[0]);
        }

        // 4. Count how many coins each coin is waiting for
        int[] waiting = new int[n];
        for (int i = 0; i < n - 1; i++) {
            if (a[i] == 1) waiting[i + 1]++;
            else           waiting[i]++;
        }

        // 5. Start with all ready coins
        Deque<Integer> ready = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            if (waiting[i] == 0) ready.add(i);
        }

        // 6. Greedy loop: remove a ready coin, update its dependents
        int[] flips = new int[n];
        int k = 0;
        while (!ready.isEmpty()) {
            int i = ready.poll();
            flips[k++] = i;

            if (i + 1 < n && a[i] == 1) {
                if (--waiting[i + 1] == 0) ready.add(i + 1);
            }
            if (i - 1 >= 0 && a[i - 1] == 0) {
                if (--waiting[i - 1] == 0) ready.add(i - 1);
            }
        }

        return new Result(true, flips);
    }

    // Replays flips on the original row to prove the answer is valid
    public static boolean verify(char[] coins, int[] flips) {
        int n = coins.length;
        char[] c = coins.clone();
        boolean[] removed = new boolean[n];
        for (int i : flips) {
            if (removed[i] || c[i] != 'H') return false;
            removed[i] = true;
            if (i - 1 >= 0 && !removed[i - 1]) c[i - 1] = (c[i - 1] == 'H') ? 'T' : 'H';
            if (i + 1 < n && !removed[i + 1])   c[i + 1] = (c[i + 1] == 'H') ? 'T' : 'H';
        }
        for (boolean r : removed) if (!r) return false;
        return true;
    }
}