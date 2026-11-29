
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class WineTestDesigner {

    private static final int TOTAL_BARRELS = 1000;
    private static final int TASTING_DAYS = 5;

    public static WineResult designWineTests(int testers) {

        // Check whether we have enough unique combinations
        if (!hasEnoughCombinations(testers)) {

            return new WineResult(
                    false,
                    new ArrayList<>(),
                    new HashMap<>()
            );
        }

        // Initialize the schedule
        List<List<List<Integer>>> schedule = new ArrayList<>();

        for (int i = 0; i < testers; i++) {

            List<List<Integer>> testerSchedule = new ArrayList<>();

            for (int day = 0; day < TASTING_DAYS; day++) {
                testerSchedule.add(new ArrayList<>());
            }

            schedule.add(testerSchedule);
        }

        // Initialize the decoder
        Map<String, Integer> decoder = new HashMap<>();

        // Initialize the recursive generation variables
        int[] combination = new int[testers];
        int[] nextBarrelId = {1};

        // Start generating combinations
        generateCombinations(
                0,
                combination,
                nextBarrelId,
                testers,
                schedule,
                decoder
        );
        return new WineResult(true, schedule, decoder);
    }


    // Check if 6^testers is at least 1000
    private static boolean hasEnoughCombinations(int testers) {

        if (testers < 0) {
            return false;
        }

        long combinations = 1;

        for (int i = 0; i < testers; i++) {

            if (combinations >= TOTAL_BARRELS) {
                return true;
            }

            combinations *= 6;
        }

        return combinations >= TOTAL_BARRELS;
    }


    // Recursively generate all combinations
    private static void generateCombinations(
            int testerIndex,
            int[] combination,
            int[] nextBarrelId,
            int testers,
            List<List<List<Integer>>> schedule,
            Map<String, Integer> decoder) {

        // Stop after assigning all 1000 barrels
        if (nextBarrelId[0] > TOTAL_BARRELS) {
            return;
        }

        // Base case: a complete combination has been generated
        if (testerIndex == testers) {

            String key = generateKey(combination);

            // Map the combination to its barrel ID
            decoder.put(key, nextBarrelId[0]);

            // Add the barrel to the appropriate tester/day lists
            for (int i = 0; i < testers; i++) {

                int day = combination[i];

                if (day != 0) {
                    schedule.get(i)
                            .get(day - 1)
                            .add(nextBarrelId[0]);
                }
            }

            nextBarrelId[0]++;

            return;
        }

        // Try all six possible values: 0, 1, 2, 3, 4, 5
        for (int i = 0; i <= 5; i++) {

            combination[testerIndex] = i;

            generateCombinations(
                    testerIndex + 1,
                    combination,
                    nextBarrelId,
                    testers,
                    schedule,
                    decoder
            );

            // Stop exploring when all barrels are assigned
            if (nextBarrelId[0] > TOTAL_BARRELS) {
                return;
            }
        }
    }


    // Convert an integer combination into a String key
    public static String generateKey(int[] combination) {

        StringBuilder key = new StringBuilder();

        for (int value : combination) {
            key.append(value);
        }

        return key.toString();
    }

    public static int decodePoisonedBarrel(
            int[] results,
            Map<String, Integer> decoder) {

        String key = generateKey(results);

        Integer poisonedBarrel = decoder.get(key);

        if (poisonedBarrel == null) {
            return -1;
        }

        return poisonedBarrel;
    }
}
