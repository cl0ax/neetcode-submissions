class Solution {
    public int maxProfit(int[] prices) {

         
        for(int i = 0; i < prices.length; i++) {
            int maxP = 0;
            for(int j = i + 1; j < prices.length; j++) {
                maxP = Math.max( prices[j] - prices[j], maxP );

            }
        }
        return maxP; 
    }
}
