class Solution {
    public int maxProfit(int[] prices) {

        int profit = 0, min, n = prices.length, todayProfit;
        int[] arr = new int[n];

        min = prices[0];
        arr[0] = 0;

        for( int i = 1; i < n ; i++){

            todayProfit = prices[i] - min;

            if(todayProfit > profit){
                profit = todayProfit;
                // arr[i] = todayProfit;

            } else{
                // arr[i] = arr[i-1];
            }

            if(prices[i] < min) min = prices[i];

            System.out.println(i +" : "+Arrays.toString(arr));

        }

        return profit;

        
    }
}
