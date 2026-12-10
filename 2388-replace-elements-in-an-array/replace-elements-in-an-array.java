class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> hash = new HashMap();
        for(int i = 0;i<nums.length;i++) {
            hash.put(nums[i], i);
        }

        for(int[] op: operations) {
            int oldValue = op[0];
            int newValue = op[1];
            int index = hash.get(oldValue);
            hash.remove(oldValue);
            nums[index] = newValue;
            hash.put(newValue, index);
        }
        return nums;
    }
}