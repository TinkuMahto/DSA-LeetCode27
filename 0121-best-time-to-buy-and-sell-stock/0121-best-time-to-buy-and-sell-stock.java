class Solution {
    public int maxProfit(int[] prices) {

        int n = prices.length;
        int profit = 0;
        int minCost = prices[0];

        for(int i = 1; i<n; i++) {
            int currProfit = prices[i] - minCost;
            if(profit < currProfit) {
                profit = currProfit;
            }
            if(prices[i] < minCost){
                minCost = prices[i];
            }
        }
        return profit;
    }
}