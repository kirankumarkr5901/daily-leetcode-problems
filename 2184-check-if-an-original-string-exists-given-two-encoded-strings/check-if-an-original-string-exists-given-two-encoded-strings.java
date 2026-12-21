class Solution {
    private String s1, s2;
    private int n, m;
    private Boolean[][][] memo;
    private static final int OFFSET = 1000;

    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;
        this.n = s1.length();
        this.m = s2.length();
        this.memo = new Boolean[n + 1][m + 1][2001];
        return dfs(0, 0, 0);
    }

    // diff > 0: s1 has 'diff' pending wildcard chars to match against s2
    // diff < 0: s2 has '-diff' pending wildcard chars to match against s1
    private boolean dfs(int i, int j, int diff) {
        if (i == n && j == m) return diff == 0;
        if (memo[i][j][diff + OFFSET] != null) return memo[i][j][diff + OFFSET];

        boolean res = false;

        // 1) s1 has digits: try every way of splitting the number (1-3 digits)
        if (i < n && Character.isDigit(s1.charAt(i))) {
            int val = 0;
            for (int k = i; k < n && Character.isDigit(s1.charAt(k)); k++) {
                val = val * 10 + (s1.charAt(k) - '0');
                if (dfs(k + 1, j, diff + val)) { res = true; break; }
            }
        }
        // 2) s2 has digits: same thing, reducing diff
        else if (j < m && Character.isDigit(s2.charAt(j))) {
            int val = 0;
            for (int k = j; k < m && Character.isDigit(s2.charAt(k)); k++) {
                val = val * 10 + (s2.charAt(k) - '0');
                if (dfs(i, k + 1, diff - val)) { res = true; break; }
            }
        }
        // 3) Both pointers are on letters (or at the end)
        else if (diff == 0) {
            if (i < n && j < m && s1.charAt(i) == s2.charAt(j)) {
                res = dfs(i + 1, j + 1, 0);
            }
        } else if (diff > 0) {
            // s1's wildcard absorbs one letter from s2
            if (j < m) res = dfs(i, j + 1, diff - 1);
        } else {
            // s2's wildcard absorbs one letter from s1
            if (i < n) res = dfs(i + 1, j, diff + 1);
        }

        memo[i][j][diff + OFFSET] = res;
        return res;
    }
}