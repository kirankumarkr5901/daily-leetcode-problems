class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long[] prefix = new long[n];
        prefix[0] = nums[0];
        for(int i = 1;i<n;i++) {
            prefix[i] = prefix[i-1] + nums[i];
        }
        int minDiff = Integer.MAX_VALUE;
        int minDiffIndex = n;
        for(int i = 0;i<n;i++) {
            long leftAvg = prefix[i] / (i+1);
            long rightAvg = i == n-1 ? 0: (prefix[n-1] - prefix[i]) / (n - i - 1);
            long diffAvg = Math.abs(leftAvg - rightAvg);
            if(diffAvg < (long)minDiff) {
                minDiff = (int)diffAvg;
                minDiffIndex = i;
            }
        }
        return minDiffIndex;
    }
}