class Solution {
    public int majorityElement(int[] nums) {
        int n = nums.length;
        int result = -1;
        HashMap<Integer, Integer> map = new HashMap<>();

        //find the frequency of each elements
        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        //check the majoruty element
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            if (entry.getValue() > n / 2) {
                return entry.getKey();
            }
        }
        return -1;
    }
}