class Solution {
    public int titleToNumber(String columnTitle) {

        int n = columnTitle.length();

        int result = 0;

        for (int i = 0; i < n; i++) {
            char ch = columnTitle.charAt(i);
            int k = n - i - 1;
            int val = 1;
            while (k > 0) {
                val *= 26;
                k--;
            }
            val *= (ch - 'A' + 1);

            result += val;
        }
        return result;

    }
}