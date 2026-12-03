class Solution {
    int dp[][];

    public int uniquePaths(int m, int n) {
        dp = new int[m+1][n+1];

        for(int i = 0; i < m+1; i++) {
            Arrays.fill(dp[i], -1);
        }

        return solve(1, 1, m, n);
    }

    int solve(int i, int j, int m, int n) {
        if(i > m || j > n) return 0;

        if(i == m && j == n) return 1;

        if(dp[i][j] != -1) return dp[i][j];

        int right = solve(i, j+1, m, n);
        int down = solve(i+1, j, m, n);

        return dp[i][j] = right + down;
    }
}