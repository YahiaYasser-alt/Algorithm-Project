import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter n: ");
        int size = in.nextInt();

        List<int[]> removed = KillingSquares.breakAllSquares(size);

        System.out.println("Number of removed toothpicks: " + removed.size());
        System.out.println("Removed toothpicks (H = horizontal, V = vertical, as (row, col)):");
        for (int[] t : removed)
            System.out.println((t[0] == 0 ? "H" : "V") + "(" + t[1] + ", " + t[2] + ")");
    }
}
