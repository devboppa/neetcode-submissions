class Solution {
    public int maxProfit(int[] prices) {
        int maxProfit = 0;
        int left = 0;
        for(int right = 0; right < prices.length; right++){
            if(prices[right] < prices[left]) left = right;
            int currProfit = prices[right] - prices[left];
            maxProfit = Math.max(maxProfit, currProfit);
        }
        return maxProfit;
    }
}
