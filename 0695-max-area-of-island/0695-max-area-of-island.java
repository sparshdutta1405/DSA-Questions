class Solution {

    private static final int[] DIRS = {-1, 0, 1, 0, -1};

    public int maxAreaOfIsland(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        int maxArea = 0;

        for(int r = 0; r < rows; r++){
            for(int c = 0; c < cols; c++){
                if(grid[r][c] == 1){
                    maxArea = Math.max(maxArea, dfs(grid, r, c, rows, cols));
                }
            }
        }
        return maxArea;
    }

    private int dfs(int[][] grid, int r, int c, int rows, int cols){
        if (r < 0 || r >= rows || c < 0 || c >= cols || grid[r][c] == 0) {
            return 0;
        }

        grid[r][c] = 0;

        int area = 1;
        for( int i = 0; i < 4; i++){
            area += dfs(grid, r + DIRS[i], c + DIRS[i + 1], rows, cols);
        }

        return area;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna