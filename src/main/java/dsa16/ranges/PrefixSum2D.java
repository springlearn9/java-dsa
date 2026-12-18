package dsa16.ranges;

public class PrefixSum2D {
    private final long[][] prefix;
    private final int rows;
    private final int columns;

    public PrefixSum2D(int[][] matrix) {
        rows = matrix.length;
        columns = rows == 0 ? 0 : matrix[0].length;
        prefix = new long[rows + 1][columns + 1];
        for (int row = 0; row < rows; row++) {
            if (matrix[row].length != columns) {
                throw new IllegalArgumentException("Matrix must be rectangular");
            }
            for (int column = 0; column < columns; column++) {
                prefix[row + 1][column + 1] = matrix[row][column] + prefix[row][column + 1]
                        + prefix[row + 1][column] - prefix[row][column];
            }
        }
    }

    public long sum(int rowFrom, int columnFrom, int rowTo, int columnTo) {
        java.util.Objects.checkFromToIndex(rowFrom, rowTo, rows);
        java.util.Objects.checkFromToIndex(columnFrom, columnTo, columns);
        return prefix[rowTo][columnTo] - prefix[rowFrom][columnTo]
                - prefix[rowTo][columnFrom] + prefix[rowFrom][columnFrom];
    }

    public static void main(String[] args) {
        PrefixSum2D grid = new PrefixSum2D(new int[][]{{1, 2, 3}, {4, 5, 6}});
        System.out.println(grid.sum(0, 1, 2, 3)); // 16
    }
}
