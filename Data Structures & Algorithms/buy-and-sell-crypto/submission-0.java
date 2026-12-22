class Solution {
    public int maxProfit(int[] prices) {
        int max_profit = 0, key = prices[0];
        for (int i = 1; i < prices.length; i++) {
            if (prices[i] < key ) {
                key = prices[i];
            }
            else if (prices[i] > key) {
                max_profit = Math.max(max_profit, prices[i] - key);
            }
        }
        return max_profit;
    }
}
