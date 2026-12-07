class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();

        int foodCount = 0;
        int i=0;
        while(i < n) {
            if(hamsters.charAt(i) == 'H') {
                if(i+1 < n && hamsters.charAt(i+1) == '.'){
                    foodCount++;
                    i += 3;
                }else if(i-1 >= 0 && hamsters.charAt(i-1) == '.') {
                    foodCount++;
                    i++;
                }else{
                    return -1;
                }
            }else{
                i++;
            }
        }
        return foodCount;
    }
}