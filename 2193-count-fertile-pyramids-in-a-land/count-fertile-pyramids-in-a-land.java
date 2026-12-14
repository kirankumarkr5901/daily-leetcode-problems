class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        int[][] f = new int[m][n];
        int ans = 0;

        // Normal pyramids: process from the bottom row up
        for (int i = m - 1; i >= 0; i--) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 0) {
                    f[i][j] = 0;
                } else if (i == m - 1 || j == 0 || j == n - 1) {
                    f[i][j] = 1;
                } else {
                    f[i][j] = Math.min(f[i + 1][j],
                              Math.min(f[i + 1][j - 1], f[i + 1][j + 1])) + 1;
                    ans += f[i][j] - 1;
                }
            }
        }

        // Inverse pyramids: process from the top row down
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 0) {
                    f[i][j] = 0;
                } else if (i == 0 || j == 0 || j == n - 1) {
                    f[i][j] = 1;
                } else {
                    f[i][j] = Math.min(f[i - 1][j],
                              Math.min(f[i - 1][j - 1], f[i - 1][j + 1])) + 1;
                    ans += f[i][j] - 1;
                }
            }
        }

        return ans;
    }
}