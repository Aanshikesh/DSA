class Solution {
    int[][] dp;

    public int countSquares(int[][] matrix) {
        int n = matrix.length;
        int m = matrix[0].length;

        dp = new int[n][m];

        for(int i = 0; i < n; i++) {
            Arrays.fill(dp[i], -1);
        }

        int ans = 0;

        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {
                ans += solve(matrix, i, j);
            }
        }

        return ans;
    }

    int solve(int[][] matrix, int i, int j) {

        if(i >= matrix.length || j >= matrix[0].length)
            return 0;

        if(matrix[i][j] == 0)
            return 0;

        if(dp[i][j] != -1)
            return dp[i][j];

        int right = solve(matrix, i, j+1);
        int down = solve(matrix, i+1, j);
        int diagonal = solve(matrix, i+1, j+1);

        return dp[i][j] = 1 + Math.min(right,
                              Math.min(down, diagonal));
    }
}