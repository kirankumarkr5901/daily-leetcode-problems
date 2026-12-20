class Solution {
    public long subArrayRanges(int[] nums) {
        return sum(nums, true) - sum(nums, false);
    }

    private long sum(int[] a, boolean isMax) {
        int n = a.length;
        long total = 0;
        Deque<Integer> st = new ArrayDeque<>();
        for (int r = 0; r <= n; r++) {
            while (!st.isEmpty() && (r == n ||
                    (isMax ? a[st.peek()] <= a[r] : a[st.peek()] >= a[r]))) {
                int mid = st.pop();
                int left = st.isEmpty() ? -1 : st.peek();
                total += (long) a[mid] * (mid - left) * (r - mid);
            }
            st.push(r);
        }
        return total;
    }
}