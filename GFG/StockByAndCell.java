class Solution {
    public int maxProfit(int[] prices) {
        // Code here
        int maxe = 0;
        int maxp = 0;
        int n = prices.length;
        for(int i = n-1; i >= 0; i--){
            maxe = Math.max(maxe, prices[i]);
            maxp = Math.max(maxp, maxe-prices[i]);
        }
        return maxp;
    }
}
