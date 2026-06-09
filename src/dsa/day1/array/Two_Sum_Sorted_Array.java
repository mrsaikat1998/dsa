package dsa.day1.array;

import java.util.HashMap;
import java.util.Map;

public class Two_Sum_Sorted_Array {

	public static int[] twoSum(int[] arr, int target) {
		int left = 0, right = arr.length - 1;
		while (left < right) {
			int twoSum = arr[left] + arr[right];

			if (twoSum == target) {
				return new int[] { left, right };
			} else if (twoSum < target) {
				left++;
			} else {
				right--;
			}
		}

		return new int[] { -1, -1 };
	}

}
