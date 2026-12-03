class Solution {
    int[][][] dp;

    public int cherryPickup(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;

        dp = new int[n][m][m];

        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {
                Arrays.fill(dp[i][j], -1);
            }
        }

        return solve(grid, 0, 0, m-1);
    }

    int solve(int[][] grid, int i, int j1, int j2) {
        int n = grid.length;
        int m = grid[0].length;

        // Invalid positions
        if(j1 < 0 || j1 >= m || j2 < 0 || j2 >= m)
            return (int)-1e9;

        // Base case: last row
        if(i == n-1) {
            if(j1 == j2)
                return grid[i][j1];

            return grid[i][j1] + grid[i][j2];
        }

        if(dp[i][j1][j2] != -1)
            return dp[i][j1][j2];

        int maxi = Integer.MIN_VALUE;

        // Explore all 9 possible combinations
        for(int dj1 = -1; dj1 <= 1; dj1++) {
            for(int dj2 = -1; dj2 <= 1; dj2++) {

                int value = 0;

                if(j1 == j2)
                    value = grid[i][j1];
                else
                    value = grid[i][j1] + grid[i][j2];

                value += solve(grid, i+1, j1+dj1, j2+dj2);

                maxi = Math.max(maxi, value);
            }
        }

        return dp[i][j1][j2] = maxi;
    }
}