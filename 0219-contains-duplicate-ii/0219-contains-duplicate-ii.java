class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {

        HashSet<Integer> set = new HashSet<>();

        for(int i=0; i<nums.length; i++) {
            //if element contains in the window retur true
            if(set.contains(nums[i])){
                return true;
            }

            set.add(nums[i]);

            //if set size > k then remove the earliest added elemet
            if(set.size() > k) {
                set.remove(nums[i-k]);
            }
            
        }
        return false;
    }
}