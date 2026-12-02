import java.util.*;

public class PointColoring {

    public static char[] colorPoints(int n, int[][] points) {
        char[] colors = new char[n];
        Arrays.fill(colors, 'B');                 // start: everything black

        Map<Integer, Integer> xId = new HashMap<>();
        Map<Integer, Integer> yId = new HashMap<>();
        int[][] ends = new int[n][2];             // ends[i] = {x-line id, y-line id}
        int stationCount = 0;

        for (int i = 0; i < n; i++) {
            int x = points[i][0], y = points[i][1];
            if (!xId.containsKey(x)) xId.put(x, stationCount++);
            if (!yId.containsKey(y)) yId.put(y, stationCount++);
            ends[i][0] = xId.get(x);
            ends[i][1] = yId.get(y);
        }

        List<List<Integer>> adj = new ArrayList<>();
        for (int s = 0; s < stationCount; s++) adj.add(new ArrayList<>());
        for (int i = 0; i < n; i++) {
            adj.get(ends[i][0]).add(i);
            adj.get(ends[i][1]).add(i);
        }

        int[] diff = new int[stationCount];       // black minus white on each line
        for (int s = 0; s < stationCount; s++) diff[s] = adj.get(s).size();

        while (true) {
            int L = -1;
            for (int s = 0; s < stationCount; s++) {
                if (Math.abs(diff[s]) >= 2) { L = s; break; }
            }
            if (L == -1) break;

            char want = diff[L] > 0 ? 'B' : 'W';
            List<Integer> walk = new ArrayList<>();
            boolean[] used = new boolean[n];
            int s = L;

            while (true) {
                int e = -1;
                for (int i : adj.get(s)) {
                    if (colors[i] == want && !used[i]) { e = i; break; }
                }
                used[e] = true;
                walk.add(e);
                s = (ends[e][0] == s) ? ends[e][1] : ends[e][0];

                int sign = (want == 'B') ? 1 : -1;
                if (diff[s] * sign >= 1) break;

                want = (want == 'B') ? 'W' : 'B';
            }

            for (int e : walk) {
                int change = (colors[e] == 'B') ? -2 : 2;
                colors[e] = (colors[e] == 'B') ? 'W' : 'B';
                diff[ends[e][0]] += change;
                diff[ends[e][1]] += change;
            }
        }
        return colors;
    }

    public static boolean isBalanced(int[][] points, char[] colors) {
        Map<String, Integer> count = new HashMap<>();
        for (int i = 0; i < points.length; i++) {
            int d = colors[i] == 'B' ? 1 : -1;
            count.merge("v" + points[i][0], d, Integer::sum);
            count.merge("h" + points[i][1], d, Integer::sum);
        }
        for (int v : count.values()) if (Math.abs(v) > 1) return false;
        return true;
    }
}