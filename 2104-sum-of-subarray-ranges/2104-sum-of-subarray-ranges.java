class Solution {
    public long subArrayRanges(int[] nums) {
        return sum(nums, true) - sum(nums, false);
    }

    private long sum(int[] nums, boolean max) {
        int n = nums.length;
        long ans = 0;
        Deque<Integer> st = new ArrayDeque<>();

        for (int r = 0; r <= n; r++) {
            while (!st.isEmpty() && (r == n ||
                    (max ? nums[st.peek()] < nums[r] : nums[st.peek()] > nums[r]))) {
                int i = st.pop();
                int left = st.isEmpty() ? -1 : st.peek();
                ans += (long) nums[i] * (i - left) * (r - i);
            }
            if (r < n) st.push(r);
        }
        return ans;
    }
}