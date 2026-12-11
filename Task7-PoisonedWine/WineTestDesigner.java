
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

        // Initialize the list of all barrels
        List<Integer> barrels = new ArrayList<>();
        for (int i = 1; i <= TOTAL_BARRELS; i++) {
            barrels.add(i);
        }

        // Start the Divide and Conquer algorithm
        decoder = divideAndConquer(
                barrels,
                0,
                "",
                testers
        );
        // Generate the schedule using the decoder
        for (Map.Entry<String, Integer> entry : decoder.entrySet()) {

            String key = entry.getKey();
            int barrelId = entry.getValue();

            for (int i = 0; i < testers; i++) {

                int day = key.charAt(i) - '0';

                if (day != 0) {
                    schedule.get(i).get(day - 1).add(barrelId);
                }
            }
        }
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

    private static Map<String, Integer> divideAndConquer(
            List<Integer> barrels,
            int testerIndex,
            String prefix,
            int testers) {

        Map<String, Integer> result = new HashMap<>();

        // Base case: all testers have been processed.
        if (barrels.isEmpty()) {
            return result;
        }

        if (testerIndex == testers) {
            // Each complete outcome combination identifies one barrel.
            if (barrels.size() == 1) {
                result.put(prefix, barrels.get(0));
            }
            return result;
        }

        // DIVIDE: Create six smaller groups.
        List<List<Integer>> groups = new ArrayList<>();

        for (int i = 0; i < 6; i++) {
            groups.add(new ArrayList<>());
        }

        // Distribute barrels among the six groups.
        // Calculate the maximum capacity of each group.
        int groupCapacity = 1;

        for (int i = testerIndex + 1; i < testers; i++) {
            groupCapacity *= 6;
        }

        // Distribute barrels according to the remaining capacity.
        int index = 0;

        for (int i = 0; i < 6; i++) {

            int end = Math.min(index + groupCapacity, barrels.size());

            while (index < end) {
                groups.get(i).add(barrels.get(index));
                index++;
            }
        }

        // CONQUER: Process each group recursively.
        // COMBINE: Merge the results returned by each group.
        for (int outcome = 0; outcome < 6; outcome++) {

            Map<String, Integer> childResult =
                    divideAndConquer(
                            groups.get(outcome),
                            testerIndex + 1,
                            prefix + outcome,
                            testers
                    );

            result.putAll(childResult);
        }

        return result;
    }

}
