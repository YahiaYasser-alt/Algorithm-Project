public class Main {
    public static void main(String[] args) {
        ColoredTromino.Tromino[] t1 = ColoredTromino.tileTromino(2, 0, 0);
        ColoredTromino.printResult(2, 0, 0, t1);

        ColoredTromino.Tromino[] t2 = ColoredTromino.tileTromino(2, 2, 1);
        ColoredTromino.printResult(2, 2, 1, t2);

        ColoredTromino.Tromino[] t3 = ColoredTromino.tileTromino(3, 3, 5);
        ColoredTromino.printResult(3, 3, 5, t3);

        ColoredTromino.Tromino[] t4 = ColoredTromino.tileTromino(4, 11, 4);
        ColoredTromino.printResult(4, 11, 4, t4);
    }
}
