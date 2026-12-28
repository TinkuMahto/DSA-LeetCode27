class Solution {
    public List<List<Integer>> generate(int numRows) {

        List<List<Integer>>result = new ArrayList<>();
       
        result.add(new ArrayList<>(Arrays.asList(1)));
        for(int n=1; n < numRows; n++) {
            List<Integer> level = new ArrayList<>();
            for(int r = 0; r <= n; r++){
                level.add(ncr(n,r));
            }
            result.add(level);
        }
        return result;
    }
    private int ncr(int n, int r) {

        if(r < 0 || r > n) return 0;
        if(r == 0 || n == r) return 1;

        int res = 1;

        for(int i = 1; i <= r; i++) {
            res = res*(n-i+1)/i;
        }
        return res;
    }
}