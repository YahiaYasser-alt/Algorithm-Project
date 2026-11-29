package org.example;
import java.util.*;
public class KingArthur {
    static final int MAX_N = 22;

    public static int[] seatKnights(int n, boolean[][] friends) {
        if (n <= 2 || n > MAX_N) {
            throw new IllegalArgumentException("n must be in [3, " + MAX_N + "]");
        }
        int[] adj = new int[n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i != j && friends[i][j]) {
                    adj[i] |= (1 << j);
                }
            }
        }
        int full = (1 << n) - 1;
        int[] dp = new int[1 << n];
        dp[1] = 1;
        for (int S = 1; S <= full; S += 2) {
            if (dp[S] == 0) continue;
            for (int u = 1; u <n; u++) {
                if ((S & (1 << u)) != 0) continue;
                if ((adj[u] & dp[S]) != 0) {
                    dp[S | (1 << u)] |= (1 << u);
                }
            }
        }

        int last = -1;
        for (int v = 1; v < n; v++) {
            boolean canBeLast   = (dp[full] & (1 << v)) != 0;
            boolean friendOfZero = (adj[v] & 1) != 0;
            if (canBeLast && friendOfZero) {
                last = v;
                break;
            }
        }
        if (last == -1) {
            return null;
        }
        int[] seating = new int[n];
        int S = full;
        int cur = last;

        for (int pos = n - 1; pos >= 1; pos--) {
            seating[pos] = cur;
            int previousGroup = S & ~(1 << cur);
            int candidates = dp[previousGroup] & adj[cur];
            int prev = Integer.numberOfTrailingZeros(candidates);
            S = previousGroup;
            cur = prev;
        }
        seating[0] = 0;
        return seating;
    }
}
