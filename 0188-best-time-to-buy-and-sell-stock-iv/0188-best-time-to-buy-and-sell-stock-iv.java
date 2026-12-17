class Solution {
    public int maxProfit(int k, int[] prices) {

        if(k >= prices.length / 2){
            int max_profit = 0;
            
            for(int i = 1; i<prices.length; i++){
                if(prices[i] > prices[i-1]){
                    max_profit += prices[i] - prices[i-1];
                }
            }

            return max_profit;
        }

        int[] buy = new int[k+1];
        int[] sell = new int[k+1];

        for(int i = 0; i<=k; i++){
            buy[i] = prices[0];
        }

        for(int i = 1; i<prices.length; i++){
            for(int j = 1; j<=k; j++){
                buy[j] = Math.min(buy[j] , prices[i] - sell[j-1]);
                sell[j] = Math.max(sell[j] , prices[i] - buy[j]);
            }
        }

        return sell[k];
    }
}