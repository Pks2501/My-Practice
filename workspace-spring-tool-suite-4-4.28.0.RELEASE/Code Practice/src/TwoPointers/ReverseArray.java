package TwoPointers;

import java.util.Arrays;

public class ReverseArray {
	public static void main(String[] args) {
		int[] nums = { 1, 1, 2, 2, 3, 4, 4 };
		int[] result = getReverseArray(nums);
		for (int num : result) {
			System.out.println(num + " ");
		}
	}

	private static int[] getReverseArray(int[] nums) {
		int left = 0;
		int right = nums.length - 1;
		// List<Integer> list = new ArrayList<>();
		// int[] temp1 = new int[nums.length];
		while (left < right) {
			int temp = nums[left];
			nums[left] = nums[right];
			nums[right] = temp;
			// System.out.println("Temp of elements :" + temp);//4,4,3,
			left++;
			right--;
		}
		int [] removeDuplicates = Arrays.stream(nums).distinct().toArray();
		return removeDuplicates;
	}

}
