class Solution {
    public List<String> summaryRanges(int[] nums) {

        int n = nums.length;
        List<String> result = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {

                if (j + 1 < n) {
                    if(nums[j] != nums[j + 1] - 1) {
                        String str = "";
                        if (i != j) {
                            str = nums[i] + "->" + nums[j];
                        } else {
                            str = "" + nums[i];
                        }
                        result.add(str);
                        i = j;
                        break;
                    }else {
                        continue;
                    }
                }
                String str = "";
                if (i != j) {
                    str = nums[i] + "->" + nums[j];
                    i = j;
                }else {
                    str = "" + nums[i]; 
                }
                result.add(str);
                
            }
        }
        return result;
    }
}