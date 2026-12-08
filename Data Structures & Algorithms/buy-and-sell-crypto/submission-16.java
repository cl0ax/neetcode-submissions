class Solution {
    public int maxProfit(int[] prices) {

        int l = 0; 
        int r = l + 1; 
        int maxP = 0; 
        int currP = 0;
        while( l < r ) {
            currP = prices[r] - prices[l]; 
            while( currP < maxP ) {
                r++; 
                currP = prices[r] - prices[l];
            }
            maxP = Math.max( maxP, currP );
            l = r; 
            r++; 

        }
        return maxP; 
    }
}
