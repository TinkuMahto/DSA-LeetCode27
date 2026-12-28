class Solution {
    public List<Integer> getRow(int rowIndex) {

        List<Integer> row = new ArrayList<>();

        if(rowIndex == 0) {
            return new ArrayList<>(Arrays.asList(1));
        }

        for(int i=0; i<= rowIndex; i++) {
            row.add(ncr(rowIndex, i));
        }
        return row;
    }
    private int ncr(int n, int r){

        if(r < 0 || r > n) return 0;
        if(r == 0 || r == n) return 1;

        long res = 1;
        for(int i = 1; i <= r; i++) {
            res = (long)res * (n-i+1) / i;
        }
        return (int)res;
    }
}