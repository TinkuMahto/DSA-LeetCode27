class Solution {
    public int secondHighest(String s) {
        int large = -1;
        int secondLarge = -1;
        HashSet<Integer> set = new HashSet<>();
        for(int i=0; i<=9; i++) {
            set.add(i);
        }
        for(int i=0;i<s.length(); i++) {
            int  val = s.charAt(i) - '0';
            if(set.contains(val)) {
                if(val > large){
                    secondLarge = large;
                    large = val;
                }else if(val != large && val > secondLarge ) {
                    secondLarge = val;
                }
            }
        }
        return secondLarge;


    }
}