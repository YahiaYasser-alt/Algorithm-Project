package org.example;
import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class TestCases {
    static void main(String[] args) {
        // ==============================
        // TEST 1: Complete graph (n = 3)
        // ==============================

        int n1 = 3;

        boolean[][] friends1 = {
                {false, true, true},
                {true, false, true},
                {true, true, false}
        };

        System.out.println("Test 1:");
        int[] seating1 = KingArthur.seatKnights(n1, friends1);
        System.out.println("Seating: " + Arrays.toString(seating1));


        // ==============================
        // TEST 2: Worked example (n = 4)
        // ==============================

        int n2 = 4;

        boolean[][] friends2 = {
                {false, true,  true,  true},
                {true,  false, true,  false},
                {true,  true,  false, true},
                {true,  false, true,  false}
        };

        System.out.println("\nTest 2:");
        int[] seating2 = KingArthur.seatKnights(n2, friends2);
        System.out.println("Seating: " + Arrays.toString(seating2));

        // ==============================
        // TEST 3: Complete bipartite K3,3 (n = 6)
        // ==============================

        int n3 = 6;

        boolean[][] friends3 = {
                {false, false, false, true,  true,  true},
                {false, false, false, true,  true,  true},
                {false, false, false, true,  true,  true},
                {true,  true,  true,  false, false, false},
                {true,  true,  true,  false, false, false},
                {true,  true,  true,  false, false, false}
        };

        System.out.println("\nTest 3:");
        int[] seating = KingArthur.seatKnights(n3, friends3);
        System.out.println("Seating: " + Arrays.toString(seating));

    }

}
