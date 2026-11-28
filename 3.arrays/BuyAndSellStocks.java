
// Problem:: You are given an array prices where prices[i] is the price of  a given stock on the ith day. You want to maximize your profit by choosing a single day to buy one stock and choosing a different day in the future to sell that stock. Return the maximum profit you can achieve from this transaction. If you can not achieve any profit, return 0.

// solution 
public class BuyAndSellStocks {

    public static int buyAndSellStocks(int[] prices) {
        int buyPrice = Integer.MAX_VALUE;
        int maxProfit = 0;

        for (int i = 0; i < prices.length; i++) {
            if (buyPrice < prices[i]) {
                int profit = prices[i] - buyPrice; // today's price - buy price = today's profit
                maxProfit = Math.max(maxProfit, profit); 
            } else {
                buyPrice = prices[i]; // update the buy price to today's price
            }
        }
        return maxProfit;

    }

    public static void main(String[] args) {
        int prices[] = {7, 1, 5, 3, 6, 4};
        
        System.out.println("MAX profit can be = " + buyAndSellStocks(prices)); // Time Complexity = O(n) and Space Complexity = O(1)

    }
}
