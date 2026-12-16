class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        if (n <= 2) return n; // with one replacement, any 1 or 2 elements can be made non-decreasing

        int[] left = new int[n];
        int[] right = new int[n];

        // left[i]: longest non-decreasing run ending at i
        left[0] = 1;
        for (int i = 1; i < n; i++) {
            left[i] = (nums[i] >= nums[i - 1]) ? left[i - 1] + 1 : 1;
        }

        // right[i]: longest non-decreasing run starting at i
        right[n - 1] = 1;
        for (int i = n - 2; i >= 0; i--) {
            right[i] = (nums[i] <= nums[i + 1]) ? right[i + 1] + 1 : 1;
        }

        int ans = 1;
        for (int i = 0; i < n; i++) {
            int a = (i > 0) ? left[i - 1] : 0;      // run on the left of i
            int b = (i < n - 1) ? right[i + 1] : 0; // run on the right of i

            if (i > 0 && i < n - 1 && nums[i - 1] > nums[i + 1]) {
                // Can't bridge both sides; extend only one
                ans = Math.max(ans, Math.max(a, b) + 1);
            } else {
                // Replace nums[i] to join the left and right runs
                ans = Math.max(ans, a + b + 1);
            }
        }
        return ans;
    }
}