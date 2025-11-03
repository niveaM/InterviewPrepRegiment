package problems.easy;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class BestTimeBuySellStock {
    public int maxProfit(int[] prices) {

        System.out.println("==========================");

        int maxProfit = 0;
        int minPrice = prices[0];
        for(int price : prices) {
            maxProfit = Integer.max(maxProfit, price - minPrice);

            minPrice = Integer.min(minPrice, price);
            System.out.println(price + ": " + minPrice + " -> " + maxProfit);
        }

        /**
         * N^2 complexity due to two for loops you can track
         * Just like the buildings question you can find the minprice and maxprofit in one go
         * 
         *  for(int i = 0; i<prices.length; i++) {
         *      maxProfit = Integer.max(
         *          maxProfit, findProfit(prices, i, prices.length -1));
         *  }
         */

        return maxProfit;
    }

    public int findProfit(int[] prices, int buyIndex, int sellIndex) {
        if (sellIndex == buyIndex) {
            return 0;
        }

        int currentProfit = prices[sellIndex] - prices[buyIndex];
        int nextProfit = findProfit(prices, buyIndex, sellIndex - 1);

        return Integer.max(currentProfit, nextProfit);
    }


    @Test
    public void test() {
        Assertions.assertEquals(5, maxProfit(new int[] {7,1,5,3,6,4}));

        Assertions.assertEquals(0, maxProfit(new int[] {7,6,4,3,1}));
    }
}
