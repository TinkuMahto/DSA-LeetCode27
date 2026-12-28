class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {

        HashMap<Integer,Integer> map1 = new HashMap<>();
        HashMap<Integer,Integer> map2 = new HashMap<>();

        for(int num : nums1) {
            map1.put(num, map1.getOrDefault(num, 0) + 1);
        }
        for(int num : nums2) {
            map2.put(num, map2.getOrDefault(num,0) + 1);
        }

        List<Integer> list = new ArrayList<>();

        for(int i = 0; i < nums1.length; i++) {
            int num = nums1[i];
            if(map1.containsKey(num) && map2.containsKey(num)) {
                int value = Math.min(map1.get(num), map2.get(num));
                for(int j = 0; j<value; j++) {
                    list.add(num);
                }
                
            }
            map1.remove(num);

        }

        int arr[] = new int[list.size()];

        for(int i=0; i<list.size(); i++) {
            arr[i] = list.get(i);
        }
        return arr;
    }
}