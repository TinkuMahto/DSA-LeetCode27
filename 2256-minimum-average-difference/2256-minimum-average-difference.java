class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long [] prefixSum = new long[n];

        prefixSum[0] = nums[0];
        
        for(int i=1; i<n; i++) {
            prefixSum[i] += prefixSum[i-1] + nums[i];
            
        }
        long totalSum = prefixSum[n-1];
        int ans = -1;
        long min = Integer.MAX_VALUE;
        for(int i=0; i<n-1; i++) {
            long avgDiff = Math.abs(prefixSum[i]/(i+1) - (totalSum-prefixSum[i])/(n-i-1));
            if(avgDiff < min) {
                min = avgDiff;
                ans = i;
            }
        }
        long avgDiff = totalSum/n;
        if(avgDiff < min) {
            min = avgDiff;
            ans = n-1;
        }
        return ans;
    }
}