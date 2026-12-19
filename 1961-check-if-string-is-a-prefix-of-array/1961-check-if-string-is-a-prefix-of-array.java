class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n = words.length;

        String sb = "";

        for(int i=0; i<n; i++) {

            sb = sb + words[i];
            if(sb.equals(s)) return true;
        }
        return false;
    }
}