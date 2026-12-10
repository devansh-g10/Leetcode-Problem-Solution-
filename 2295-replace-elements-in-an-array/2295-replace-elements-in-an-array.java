class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> mpp = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            mpp.put(nums[i], i);
        }
        for (int[] it : operations) {
            int oldVal = it[0];
            int newVal = it[1];

            int idx = mpp.get(oldVal);

            mpp.remove(oldVal);
            mpp.put(newVal, idx);

            nums[idx] = newVal;
        }

        return nums;
    }
}