class Solution {
    public long appealSum(String s) {
        int n = s.length();
        long result = 0;
        int[] arr = new int[26];
        Arrays.fill(arr, -1);

        for(int i=0; i<n; i++) {
            int idx = s.charAt(i) - 'a';
            int lastIndex = arr[idx];

            result += (long)(i- lastIndex) * (n-i);

            arr[idx] = i;
        }
        return result;
    }
}