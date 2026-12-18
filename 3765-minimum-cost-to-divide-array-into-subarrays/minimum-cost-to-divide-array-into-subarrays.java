class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] preNums = new long[n + 1];
        long[] preCost = new long[n + 1];
        for (int i = 0; i < n; i++) {
            preNums[i + 1] = preNums[i] + nums[i];
            preCost[i + 1] = preCost[i] + cost[i];
        }

        // dp[l] = minimum cost to divide nums[l..n-1]
        long[] dp = new long[n + 1];
        dp[n] = 0;

        for (int l = n - 1; l >= 0; l--) {
            long best = Long.MAX_VALUE;
            long kPart = (long) k * (preCost[n] - preCost[l]); // same for every r
            for (int r = l; r < n; r++) {
                long val = preNums[r + 1] * (preCost[r + 1] - preCost[l]) + kPart + dp[r + 1];
                best = Math.min(best, val);
            }
            dp[l] = best;
        }
        return dp[0];
    }
}