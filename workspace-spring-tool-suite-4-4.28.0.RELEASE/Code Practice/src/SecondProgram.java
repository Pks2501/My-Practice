
public class SecondProgram {
	public static void main(String[] args) {
		 int[] prices = {10, 12, 9, 11, 12};
	        int minPrice = prices[0];
	        int maxProfit = 0;

	        for (int i = 1; i < prices.length; i++) {
	            // Update minPrice if we find a lower one
	            if (prices[i] < minPrice) {
	                minPrice = prices[i];
	            }
	            // Calculate profit if sold today
	            int profit = prices[i] - minPrice;
	            if (profit > maxProfit) {
	                maxProfit = profit;
	            }
	        }

	        System.out.println("Maximum Profit: " + maxProfit);

	}

}
