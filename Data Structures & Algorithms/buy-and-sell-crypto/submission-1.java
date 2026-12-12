class Solution {
    public int maxProfit(int[] prices) {
        int maxP = 0;
        int min = prices[0];

        for(int i=1; i<prices.length; i++){
            if( prices[i]< min) min =prices[i];
            int diff = prices[i] - min;
            maxP = Math.max(maxP, diff);
        }

        return maxP;
    }
}
