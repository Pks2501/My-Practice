package Practice15July;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class SecondSmallestUsingSorted {
	public static void main(String[] args) {
		int[] nums = { 7, 3, 9, 1, 6, 2 };
		getSecondSmallestUsingSorted(nums);
	}

	private static void getSecondSmallestUsingSorted(int[] nums) {
		List<Integer> list = new ArrayList<>();
		for (int n : nums) {
			list.add(n);
		}

		System.out.println("List of Elements :" + list);
		int secondSmallest = list.stream().distinct().sorted((a,b)-> b-a).skip(2).findFirst().orElseThrow();
		System.out.println("Second Smallest :" + secondSmallest);

	}

}
	