class Solution {
    public int maxProfit(int[] prices) {

        int profit = 0, min, n = prices.length, todayProfit;

        min = prices[0];

        for( int i = 1; i < n ; i++){

            todayProfit = prices[i] - min;

            if(todayProfit > profit){
                profit = todayProfit;
            } 

            if(prices[i] < min) min = prices[i];
        }
        return profit;
    }
}

/*

Algorithm:

first we initialise the values with first values.
The best time to buy a stock is always the day it has lowest prices.
So, we keep one variable to keep track that.
Everyday we compare the profits with that minValue and updates the profits.
We also check whether that day prices are low or not, if yes then we update the min

*/
