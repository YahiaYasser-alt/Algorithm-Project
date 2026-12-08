import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import java.util.*;
 
 
public class KillingSquares{
    static int n;
    static Map<String, Integer> memo = new HashMap<>();  
    static Map<String, Integer> best = new HashMap<>();  
    
    // a square is stored as one number digits = (row, col, size)    
    static int code(int r, int c, int s) { return r * 100 + c * 10 + s; }
    static int rowOf(int q)  { return q / 100; }
    static int colOf(int q)  { return q / 10 % 10; }
    static int sizeOf(int q) { return q % 10; }

    // is any toothpick from position 'from' to 'to' removed by this mask or not
    static boolean cut(int mask, int from, int to) {
        for (int j = from; j <= to; j++)
            if ((mask >> j & 1) == 1) return true;
        return false;
    }

    
    // horizontal line k can be bottom edges of some squares or top edges of new squares
    static TreeSet<Integer> afterHLine(int k, TreeSet<Integer> alive, int mask) {
        TreeSet<Integer> out = new TreeSet<>();
        for (int q : alive) {
            int r = rowOf(q), c = colOf(q), s = sizeOf(q);
            if (r + s == k) {                                // line k is this square's bottom edge
                if (!cut(mask, c, c + s - 1)) return null;   
            } else out.add(q);                              
        }
        for (int s = 1; k + s <= n; s++)                     // new squares whose top edge is line k
            for (int c = 0; c + s <= n; c++)
                if (!cut(mask, c, c + s - 1)) out.add(code(k, c, s));
        return out;
    }

    // vertical band left and right sides of the squares that are passing through
    static TreeSet<Integer> afterVBand(TreeSet<Integer> alive, int mask) {
        TreeSet<Integer> out = new TreeSet<>();
        for (int q : alive) {
            int c = colOf(q), s = sizeOf(q);
            if (!cut(mask, c, c) && !cut(mask, c + s, c + s)) out.add(q);  // keep these squares still unbroken 
        }
        return out;
    }

    static TreeSet<Integer> apply(int step, TreeSet<Integer> alive, int mask) {
        return step % 2 == 0 ? afterHLine(step / 2, alive, mask) : afterVBand(alive, mask);
    }

    static int width(int step) { return step % 2 == 0 ? n : n + 1; }   // toothpicks on this line or band

    //  cheapest way to finish from this state 
    static int f(int step, TreeSet<Integer> alive) {
        if (step == 2 * n + 1) return 0;                     // base case sweep finished
        String key = step + ":" + alive;                     // the state
        if (memo.containsKey(key)) return memo.get(key);     // already solved
        int bestCost = Integer.MAX_VALUE, bestMask = -1;
        for (int mask = 0; mask < (1 << width(step)); mask++) {      // try every choice
            TreeSet<Integer> next = apply(step, alive, mask);
            if (next == null) continue;                            
            int rest = f(step + 1, next);                            // cost of everything after
            if (rest == Integer.MAX_VALUE) continue;
            int total = Integer.bitCount(mask) + rest;               // this choice + the rest
            if (total < bestCost) { bestCost = total; bestMask = mask; }
        }
        memo.put(key, bestCost);
        best.put(key, bestMask);
        return bestCost;
    }

    // rebuild the actual toothpicks by following the best masks 
    static List<int[]> breakAllSquares(int size) {
        n = size; memo.clear(); best.clear();
        TreeSet<Integer> alive = new TreeSet<>();
        f(0, alive);
        List<int[]> removed = new ArrayList<>();             // {0 = H or 1 = V, row, col}
        for (int step = 0; step <= 2 * n; step++) {
            int mask = best.get(step + ":" + alive);
            for (int j = 0; j < width(step); j++)
                if ((mask >> j & 1) == 1) removed.add(new int[]{step % 2, step / 2, j});
            alive = apply(step, alive, mask);
        }
        return removed;
    }
    
}
