
public class Main {

    public static void main(String[] args) {

        int[] testCases = {3, 4, 8, 10};

        for (int testers : testCases) {

            System.out.println("\n========== Test Case: "
                    + testers + " Testers ==========");

            WineResult result =
                    WineTestDesigner.designWineTests(testers);

            System.out.println("Possible: " + result.isPossible());
            System.out.println("Assigned barrels: "
                    + result.getDecoder().size());

            if (result.isPossible()) {

                int[] observedResults;

                if (testers == 4) {
                    observedResults = new int[]{2, 3, 0, 1};
                } else if(testers == 8){
                    observedResults = new int[]{
                            0, 0, 0, 0, 0, 0, 0, 0
                    };
                } else {
                    observedResults = new int[]{
                            0, 0, 0, 0, 0, 0, 0, 0, 0, 0
                    };
                }

                int poisonedBarrel =
                        WineTestDesigner.decodePoisonedBarrel(
                                observedResults,
                                result.getDecoder()
                        );

                System.out.println("Identified poisoned barrel: "
                        + poisonedBarrel);
            }
        }
    }
}
