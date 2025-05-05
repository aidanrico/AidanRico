package ap20212024;

public class Data {
    private int[][] grid;

    public Data(int numRows, int numCols) {
        grid = new int[numRows][numCols];
    }

   
    public void repopulate() {
        for (int row = 0; row < grid.length; row++) {
            for (int col = 0; col < grid[0].length; col++) {
                int upperBound = 10 * (row + col + 1);
                grid[row][col] = (int)(Math.random() * upperBound) + 1;
            }
        }
    }

    private boolean isStrictlyIncreasingColumn(int col) {
        for (int row = 1; row < grid.length; row++) {
            if (grid[row][col] <= grid[row - 1][col]) {
                return false;
            }
        }
        return true;
    }

   
    public int countIncreasingCols() {
        int count = 0;
        for (int col = 0; col < grid[0].length; col++) {
            if (isStrictlyIncreasingColumn(col)) {
                count++;
            }
        }
        return count;
    }
}
