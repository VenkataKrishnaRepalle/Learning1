package array;

public class BestTimeToBuyAndSellStock {
    public static void main(String[] args) {
        int[] prices = {7,1,5,3,6,4};
        System.out.println(maxProfit(prices));
    }

    private static int maxProfit(int[] prices) {
        int minPrice = Integer.MAX_VALUE;
        int maxProfit = 0;
        int buyValue = 0;
        int sellValue = 0;
        for(int price : prices){
            if(price < minPrice){
                minPrice = price;
            } else if (price - minPrice > maxProfit) {
                buyValue = minPrice;
                sellValue = price;
                maxProfit = price - minPrice;
            }
        }
        System.out.println("Buy Value: " + buyValue);
        System.out.println("Sell Value: " + sellValue);
        return maxProfit;
    }
}
