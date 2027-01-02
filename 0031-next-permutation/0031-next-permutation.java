class Solution {
    public void nextPermutation(int[] nums) {

        int n = nums.length;
        int index1 = -1;
        
        for(int i  = n-1; i > 0; i--) {
            if(nums[i-1] < nums[i]){
                index1 = i-1;
                break;
            }
        }
        if(index1 != -1){
            int index2 = index1;
            for(int i = n-1; i >= index1 + 1; i--) {
                if(nums[i] > nums[index1]){
                    index2 = i;
                    break;
                }
            }
            swap(nums, index1, index2);
        }
        reverse(nums, index1 + 1, n-1);
        
    }
    private void swap(int[] nums, int i, int j){
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
    private void reverse(int[] nums, int i, int j) {
        while(i < j) {
            swap(nums, i,j);
            i++;
            j--;
        }
    }
}