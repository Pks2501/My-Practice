package HackerRanks;

public class AssessmentTest {
	
	public static void main(String[] args) {
		int [] prices = {10,12,9,11,12};
		int minPrice = prices[0];
		int maxProfit =0;
		
		for(int i=1;i<prices.length;i++) { //9
			int profit = prices[i] - minPrice;//9-10=-1
			if(profit>maxProfit) {
				maxProfit = profit;
			}
			
			if(prices[i] < minPrice) {
				minPrice = prices[i];
			}
		}
		System.out.println(maxProfit);
		
	}

}
