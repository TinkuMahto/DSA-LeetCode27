class Solution {
    public long subArrayRanges(int[] nums) {

        int n = nums.length;
        long sumRange = 0;

        for(int i = 0; i < n; i++) {

            long max = nums[i];
            long min = nums[i];

            for(int j = i; j < n; j++) {
                if(nums[j] > max) {
                    max = nums[j];
                }
                if(nums[j] < min) {
                    min = nums[j];
                }

                sumRange += Math.abs(max - min);

            }

        }
        return sumRange;

    }
}