class Solution {
    public String replaceDigits(String s) {
        int n = s.length();

        StringBuilder sb = new StringBuilder();

        for(int i=0; i<n; i++) {
            char ch = s.charAt(i);
            if(i % 2 == 1) {
                ch = (char)(s.charAt(i-1)  + (ch-'0'));
            }
            sb.append(ch);
        }
        return sb.toString();
    }
}