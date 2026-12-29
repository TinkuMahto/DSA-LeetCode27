class Solution {
    public String[] findWords(String[] words) {

        int[] arr = {1,2,2,1,0,1,1,1,0,1,1,1,2,2,0,0,0,0,1,0,0,2,0,2,0,2};

        List<String> result = new ArrayList<>();

        for(String word : words){
            String temp = word.toLowerCase();
            boolean flag = true;
            for(int i = 1; i < temp.length(); i++) {
                if(arr[temp.charAt(i-1) - 'a'] != arr[temp.charAt(i) - 'a']){
                    flag = false;
                }
            }
            if(flag) {
                result.add(word);
            }
        }
        String[] ans = result.toArray(new String[0]);
        return ans;


    }
}