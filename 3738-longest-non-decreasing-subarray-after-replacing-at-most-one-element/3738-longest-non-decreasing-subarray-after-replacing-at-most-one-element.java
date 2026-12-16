class Solution {
    public int longestSubarray(int[] nums) {
        int ans = 1, prevKeep = 0, keep = 1, changed = 1;

        for (int i = 1; i < nums.length; i++) {
            boolean ordered = nums[i] >= nums[i - 1];
            int nextChanged = ordered ? changed + 1 : 2;

            if (i >= 2 && nums[i] >= nums[i - 2]) {
                nextChanged = Math.max(nextChanged, prevKeep + 2);
            }

            ans = Math.max(ans, Math.max(keep + 1, nextChanged));
            prevKeep = keep;
            keep = ordered ? keep + 1 : 1;
            changed = nextChanged;
        }

        return ans;
    }
}