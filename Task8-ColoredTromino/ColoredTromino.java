import java.util.ArrayList;
import java.util.List;

public class ColoredTromino {

    public record Cell(int row, int col) {
        @Override
        public String toString() {
            return "(" + row + "," + col + ")";
        }
    }

    public record Tromino(Cell c1, Cell c2, Cell c3, String color) {
        @Override
        public String toString() {
            return "[" + c1 + ", " + c2 + ", " + c3 + " | " + color + "]";
        }
    }

    public static Tromino[] tileTromino(int n, int missingRow, int missingCol) {
        if (n <= 1) {
            throw new IllegalArgumentException("n must be greater than 1.");
        }
        int size = 1 << n;
        if (missingRow < 0 || missingRow >= size || missingCol < 0 || missingCol >= size) {
            throw new IllegalArgumentException("Missing cell out of board bounds.");
        }

        List<Tromino> tiles = new ArrayList<>();
        divideAndTile(size, 0, 0, missingRow, missingCol, tiles);
        return tiles.toArray(new Tromino[0]);
    }

    private static void divideAndTile(int size, int top, int left, int missingRow, int missingCol, List<Tromino> tiles) {
        if (size == 2) {
            String color = ((top / 2 + left / 2) % 2 == 0) ? "Green" : "Yellow";
            Cell[] cells = new Cell[3];
            int idx = 0;
            for (int r = top; r < top + 2; r++) {
                for (int c = left; c < left + 2; c++) {
                    if (r != missingRow || c != missingCol) {
                        cells[idx++] = new Cell(r, c);
                    }
                }
            }
            tiles.add(new Tromino(cells[0], cells[1], cells[2], color));
            return;
        }

        int half = size / 2;
        int midRow = top + half;
        int midCol = left + half;

        int missingQuad = (missingRow < midRow ? 0 : 2) + (missingCol < midCol ? 0 : 1);

        Cell[] innerCorners = {
            new Cell(midRow - 1, midCol - 1),
            new Cell(midRow - 1, midCol),
            new Cell(midRow, midCol - 1),
            new Cell(midRow, midCol)
        };

        Cell[] centerCells = new Cell[3];
        int idx = 0;
        for (int q = 0; q < 4; q++) {
            if (q != missingQuad) {
                centerCells[idx++] = innerCorners[q];
            }
        }
        tiles.add(new Tromino(centerCells[0], centerCells[1], centerCells[2], "Blue"));

        int[] quadTops = {top, top, midRow, midRow};
        int[] quadLefts = {left, midCol, left, midCol};

        for (int q = 0; q < 4; q++) {
            int mRow = (q == missingQuad) ? missingRow : innerCorners[q].row();
            int mCol = (q == missingQuad) ? missingCol : innerCorners[q].col();
            divideAndTile(half, quadTops[q], quadLefts[q], mRow, mCol, tiles);
        }
    }

    public static boolean verify(int n, int missingRow, int missingCol, Tromino[] tiles) {
        int size = 1 << n;
        int expectedTiles = (size * size - 1) / 3;
        if (tiles.length != expectedTiles) {
            return false;
        }

        int[][] tileId = new int[size][size];
        String[][] tileColor = new String[size][size];
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                tileId[r][c] = -1;
            }
        }

        for (int i = 0; i < tiles.length; i++) {
            Tromino t = tiles[i];
            if (!t.color().equals("Blue") && !t.color().equals("Green") && !t.color().equals("Yellow")) {
                return false;
            }
            Cell[] cells = {t.c1(), t.c2(), t.c3()};
            for (Cell cell : cells) {
                int r = cell.row();
                int c = cell.col();
                if (r < 0 || r >= size || c < 0 || c >= size) {
                    return false;
                }
                if (r == missingRow && c == missingCol) {
                    return false;
                }
                if (tileId[r][c] != -1) {
                    return false;
                }
                tileId[r][c] = i;
                tileColor[r][c] = t.color();
            }
        }

        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                if (r == missingRow && c == missingCol) {
                    continue;
                }
                if (tileId[r][c] == -1) {
                    return false;
                }
                if (c + 1 < size && tileId[r][c + 1] != -1 && tileId[r][c + 1] != tileId[r][c]) {
                    if (tileColor[r][c].equals(tileColor[r][c + 1])) {
                        return false;
                    }
                }
                if (r + 1 < size && tileId[r + 1][c] != -1 && tileId[r + 1][c] != tileId[r][c]) {
                    if (tileColor[r][c].equals(tileColor[r + 1][c])) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public static void printResult(int n, int missingRow, int missingCol, Tromino[] tiles) {
        int size = 1 << n;
        System.out.println("n = " + n + " (" + size + "x" + size + ") | Missing: (" + missingRow + "," + missingCol + ")");
        System.out.println("Total Trominoes: " + tiles.length + " | Valid 3-Coloring: " + verify(n, missingRow, missingCol, tiles));

        String[][] board = new String[size][size];
        board[missingRow][missingCol] = " XX ";

        for (int i = 0; i < tiles.length; i++) {
            Tromino t = tiles[i];
            char prefix = t.color().charAt(0);
            String tag = String.format(" %c%02d", prefix, i + 1);
            board[t.c1().row()][t.c1().col()] = tag;
            board[t.c2().row()][t.c2().col()] = tag;
            board[t.c3().row()][t.c3().col()] = tag;
        }

        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                System.out.print(board[r][c] + " ");
            }
            System.out.println();
        }

        int previewCount = Math.min(tiles.length, 10);
        System.out.println("Placed Trominoes" + (tiles.length > previewCount ? " (first " + previewCount + " of " + tiles.length + ")" : "") + ":");
        for (int i = 0; i < previewCount; i++) {
            System.out.println("  T" + String.format("%02d", i + 1) + ": " + tiles[i]);
        }
        if (tiles.length > previewCount) {
            System.out.println("  ... (" + (tiles.length - previewCount) + " more tiles)");
        }
        System.out.println();
    }
}
