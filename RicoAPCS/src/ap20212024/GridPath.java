package ap20212024;

public class GridPath {
    private int[][] grid;

    public GridPath(int[][] g) {
        grid = g;
    }

    
    public Location getNextLoc(int row, int col) {
        boolean hasBelow = row + 1 < grid.length;
        boolean hasRight = col + 1 < grid[0].length;

        if (hasBelow && hasRight) {
            if (grid[row + 1][col] < grid[row][col + 1]) {
                return new Location(row + 1, col);
            } else {
                return new Location(row, col + 1);
            }
        } else if (hasBelow) {
            return new Location(row + 1, col);
        } else {
            return new Location(row, col + 1);
        }
    }

    
    public int sumPath(int row, int col) {
        int sum = 0;
        while (row != grid.length - 1 || col != grid[0].length - 1) {
            sum += grid[row][col];
            Location next = getNextLoc(row, col);
            row = next.getRow();
            col = next.getCol();
        }
        return sum + grid[row][col]; 
    }
}
