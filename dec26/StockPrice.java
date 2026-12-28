package dec26;

public class StockPrice {

    public static void main(String[] args) {

        int[] prices = {70, 15, 50, 30, 65, 40};

 

        int minimumPrice = prices[0];

        int buyPrice = prices[0];

        int sellPrice = prices[0];

        int bestProfit = 0;

 

        // Check each possible selling day.

        for (int i = 1; i < prices.length; i++) {

            int currentProfit = prices[i] - minimumPrice;

 

            // Update the best profitable transaction.

            if (currentProfit > bestProfit) {

                bestProfit = currentProfit;

                buyPrice = minimumPrice;

                sellPrice = prices[i];

            }

 

            // Update the minimum price for future buying.

            if (prices[i] < minimumPrice) {

                minimumPrice = prices[i];

            }

        }

 

        System.out.println("Best Trade Profit: Rs " + bestProfit);

 

        if (bestProfit > 0) {

            System.out.println("Buy @ Rs " + buyPrice

                    + ", Sell @ Rs " + sellPrice);

        } else {

            System.out.println("No profitable trade is possible.");

        }

    }

}

