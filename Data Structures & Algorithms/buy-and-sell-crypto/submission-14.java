class Solution {
    public int maxProfit(int[] prices) {

        int l = 0; 
        int r = left + 1; 
        int maxP = 0; 
        int currP = 0;
        while( l < r ) {
            currP = prices[r] - prices[l]; 
            while( currP < maxP ) {
                r++; 
            }

        }
        return maxP; 
    }
}
