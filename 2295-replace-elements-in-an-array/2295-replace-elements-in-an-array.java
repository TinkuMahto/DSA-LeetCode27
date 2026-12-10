class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {

        HashMap<Integer, Integer> map = new HashMap<>();

        //store value and index in map
        for(int i=0; i<nums.length; i++) {
            map.put(nums[i], i);
        }

        for(int[] operation : operations) {

            int oldValue = operation[0];
            int newValue = operation[1];

            //find the index of old value
            int index = map.get(oldValue);

            map.remove(oldValue);    //first remove 
            map.put(newValue, index); //then add newValue

            nums[index] = newValue;     //update the nums

        }
        return nums;
    }
}