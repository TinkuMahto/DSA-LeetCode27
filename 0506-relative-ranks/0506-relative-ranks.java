class Solution {
    public String[] findRelativeRanks(int[] score) {
        int n = score.length;

        String[] result = new String[n];
        
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0; i<n; i++){
            map.put(score[i], i);
        }

        Arrays.sort(score);

        for(int i= n-1; i >= 0; i--) {
        
            int index = map.get(score[i]);

            if(i >= n-3){
                if(i == (n-1)) result[index] = "Gold Medal";
                if(i == (n-2)) result[index] = "Silver Medal";
                if(i == (n-3)) result[index] = "Bronze Medal";
            }else{
                result[index] = "" + (n-i);
            }
            
        }
        return result;

    }
}