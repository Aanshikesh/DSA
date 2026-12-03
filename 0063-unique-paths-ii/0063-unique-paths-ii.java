import java.util.Arrays;

class Solution {

    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        int m = obstacleGrid.length;
        int n = obstacleGrid[0].length;

        // If the starting or ending cell is blocked, return 0 directly
        if (obstacleGrid[0][0] == 1 || obstacleGrid[m - 1][n - 1] == 1) {
            return 0;
        }

        int[][] dp = new int[m][n];
        for (int[] row : dp) {
            Arrays.fill(row, -1); // initialize memo table
        }

        return recur(m - 1, n - 1, obstacleGrid, dp);
    }

    public int recur(int i, int j, int[][] grid, int[][] dp) {
        // Out of bounds
        if (i < 0 || j < 0) {
            return 0;
        }

        // Obstacle
        if (grid[i][j] == 1) {
            return 0;
        }

        // Starting cell
        if (i == 0 && j == 0) {
            return 1;
        }

        if (dp[i][j] != -1) {
            return dp[i][j];
        }

        int up = recur(i - 1, j, grid, dp);
        int left = recur(i, j - 1, grid, dp);

        dp[i][j] = up + left;
        return dp[i][j];
    }
}
