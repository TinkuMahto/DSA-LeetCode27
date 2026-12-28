class Solution {
    public int thirdMax(int[] nums) {
        
        HashSet<Integer> set = new HashSet<>();
        for(int num : nums) {
            set.add(num);
        }
        int n = set.size();
        if(n == 1) return nums[0];
        if(n == 2) return Collections.max(set);
        
        int max1 = Integer.MIN_VALUE;
        int max2 = Integer.MIN_VALUE;
        int max3 = Integer.MIN_VALUE;
        
        for(int num : set) {
            if(num > max1) {
                max3 = max2;
                max2 = max1;
                max1 = num;
            }else if(num > max2) {
                max3 = max2;
                max2 =  num;
            }else if(num > max3) {
                max3 = num;
            }
        }
        return max3;
        
    }
}