package securityswitches;

import java.util.List;
import java.util.Scanner;

import static securityswitches.SecuritySwitches.generateSequence;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number of switches: ");
        int n = scanner.nextInt();

        if (n < 1) {
            System.out.println("Invalid input! Number of switches must be at least 1.");
            scanner.close();
            return;
        }

        List<Integer> toggles = SecuritySwitches.generateSequence(n);

        System.out.println("\nMinimum moves: " + toggles.size());
        System.out.println("Toggling sequence: " + toggles);

        scanner.close();
    }
}
