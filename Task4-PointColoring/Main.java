import java.util.*;

public class Main {

    public static void main(String[] args) {
        int[][][] tests = {
                {{0,0},{0,1},{0,2},{0,3}},                            // test 1: one column
                {{0,0},{1,0},{2,0},{2,1},{2,2},{0,2}},                // test 2: small mix
                {{0,0},{1,0},{0,1},{2,1},{0,2},{3,2},{1,3},{4,3}},    // test 3: the 8-point example
                {{0,0},{2,0},{0,1},{3,1},{1,2},{4,2},{1,3},{5,3},{0,4},{1,4}}  // test 4: the 10-point example
        };

        for (int[][] pts : tests) {
            char[] res = PointColoring.colorPoints(pts.length, pts);
            boolean ok = PointColoring.isBalanced(pts, res);
            System.out.println(new String(res) + (ok ? "  OK" : "  WRONG"));
        }
    }
}

