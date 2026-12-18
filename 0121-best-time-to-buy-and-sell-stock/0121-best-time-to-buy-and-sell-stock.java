class Solution {
    public int maxProfit(int[] prices) {
        int bp = prices[0];
        int maxProfit = Integer.MIN_VALUE;
        int profit = 0;
        for(int i = 1; i < prices.length; i++) {
            int sp = prices[i];
            if(bp < sp) profit = sp - bp;
            else bp = sp;
            maxProfit = Math.max(maxProfit, profit);
        }
        if (prices.length == 1) return 0;
        return maxProfit;
    }
}