//leetcode 122;
//greedy algorithm
class Solution {
    public int maxProfit(int[] prices) {
        int n = prices.length;
        int profit=0;
        // add all the profits (multiple buys and sells possible)
        for(int i=1;i<n;i++){
            if(prices[i]>prices[i-1]){
              profit+=prices[i]-prices[i-1];
            }
        }
        return profit;
    }
}
