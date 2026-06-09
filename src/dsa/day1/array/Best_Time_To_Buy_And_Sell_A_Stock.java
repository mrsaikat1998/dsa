package dsa.day1.array;

public class Best_Time_To_Buy_And_Sell_A_Stock {

	public static int maxProfit(int[] prices) {
		int minPrice = Integer.MAX_VALUE, maxProfit = 0;

		for (int price : prices) {
			minPrice = Math.min(price, minPrice);
			maxProfit = Math.max(maxProfit, price - minPrice);
		}
		return maxProfit;
	}

}
