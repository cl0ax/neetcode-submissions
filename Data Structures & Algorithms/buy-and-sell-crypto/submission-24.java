class Solution {
    public int maxProfit(int[] prices) {
        int l = 0; 
        int r = 0;
        int maxP = 0;
        int currP = 0; 
        while ( r < prices.length ){
            currP = prices[r] - prices[l];
            if( currP > maxP ) {
                l = r; 
                maxP = currP; 
            }
            r++; 
        }
        return maxP;
    }
}
