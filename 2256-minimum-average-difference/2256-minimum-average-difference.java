class Solution {
    public int minimumAverageDifference(int[] nums) {
        long sum = 0;
        for (int n : nums) {
            sum += n;
        }
        
        int n = nums.length;
        long left = 0;
        int min = 0;
        long temp = Long.MAX_VALUE;
        
        for (int i = 0; i < n; i++) {
            left += nums[i];
            
            long leftAvg = left / (i + 1);
            
            long rightAvg = 0;
            if (i < n - 1) {
                rightAvg = (sum - left) / (n - i - 1);
            }
            
            long diff = Math.abs(leftAvg - rightAvg);

            if(diff==0) return i;
            
            if (diff < temp) {
                temp = diff;
                min = i;
            }
        }
        
        return min;
    }
}