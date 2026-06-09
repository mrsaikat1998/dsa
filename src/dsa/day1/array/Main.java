package dsa.day1.array;

import java.util.Arrays;

public class Main {

	public static void main(String[] args) {
		print(Two_Sum_Sorted_Array.twoSum(new int[] { 2, 7, 11, 15 }, 9));
		print(Two_Sum.twoSum(new int[] { 3, 2, 4 }, 6));
		print(Best_Time_To_Buy_And_Sell_A_Stock.maxProfit(new int[] { 7, 1, 5, 3, 6, 4 }));
	}

	public static void print(int is) {
		System.out.println(is);
	}

	public static void print(int[] is) {
		System.out.println(Arrays.toString(is));
	}

	public static void print(int[][] arr) {
		System.out.println(Arrays.toString(arr));
	}

}
