package com.oopsPractice;

public class StockPrice {

    public static void main(String[] args) {

        int[] prices = {7, 1, 5, 3, 6, 4};

        int minPrice = prices[0];
        int maxProfit = 0;
        int buyingPrice = 0;
        int sellingPrice = 0;

        for (int i = 1; i < prices.length; i++) {

            if (prices[i] < minPrice) {
                minPrice = prices[i];
            }

            int profit = prices[i] - minPrice;

            if (profit > maxProfit) {
                maxProfit = profit;
                buyingPrice = minPrice;
                sellingPrice = prices[i];
            }
        }

        if (maxProfit > 0) {
            System.out.println("Minimum Buying Price: " + buyingPrice);
            System.out.println("Maximum Selling Price: " + sellingPrice);
        }

        System.out.println("Maximum Profit: " + maxProfit);
    }
}

