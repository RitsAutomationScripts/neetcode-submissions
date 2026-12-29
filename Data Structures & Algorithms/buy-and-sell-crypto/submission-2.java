class Solution {
    public int maxProfit(int[] prices) {

        int minPrice = 100;
        int maxPrice =0;
        int profit =0;

        for(int price : prices){
            minPrice = Math.min(minPrice,price);
            profit = price - minPrice;

            maxPrice = Math.max(maxPrice,profit);
        }

        return maxPrice;
    }
}
