class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int m = s.length();
        int n = t.length();

        if (m > n) {
            return false;
        }
        int[] left = new int[m];
        int[] right = new int[m];

        //initialize arrays
        Arrays.fill(left, n);
        Arrays.fill(right, -1);

        //CALCULATE EARLIEST MATCHING POSITIONS
        int j = 0;
        for (int i = 0; i < m; i++) {

            while (j < n && s.charAt(i) != t.charAt(j)) {
                j++;
            }

            if (j == n) {
                break;
            }

            left[i] = j;
            j++;
        }

        //calculate latest matching position
        j = n - 1;

        for (int i = m - 1; i >= 0; i--) {
            while (j >= 0 && s.charAt(i) != t.charAt(j)) {
                j--;
            }
            if (j < 0) {
                break;
            }
            right[i] = j;
            j--;
        }

        //try replacing each character
        for (int i = 0; i < m; i++) {

            int prev = (i == 0) ? -1 : left[i - 1];

            int next = (i == m - 1) ? n : right[i + 1];

            if (prev+1 < next ) {
                return true;
            }

        }
        return false;

    }
}