package securityswitches;

import java.util.*;

public class SecuritySwitches {
    public static List<Integer> generateSequence(int n) {
        // Base case
        if (n == 1) {
            return new ArrayList<>(List.of(1));
        }

        // Decrease and Conquer
        List<Integer> previous = generateSequence(n - 1);

        // Construct the new solution
        List<Integer> result = new ArrayList<>();

        // If n is odd, toggle the rightmost switch first
        if (n % 2 != 0) {
            result.add(n);
        }

        // Extend the previous solution
        for (int sw : previous) {
            result.add(sw);
            result.add(n);
        }

        return result;
    }
}
