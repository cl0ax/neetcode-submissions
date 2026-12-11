class Solution {
    public int maxProfit(int[] prices) {
        int l = 0; 
        int r = 0;
        int maxP = 0;
        int currP = 0; 
        while ( r < prices.length ){
            if( prices[r] < prices[l] ){
                l = r; 
            }
            else{
                maxP = Math.max(maxP, prices[r] - prices[l] );

            }
            r++; 
                }
        return maxP;
    }
}
//1:  l = idx:3 = (6)
