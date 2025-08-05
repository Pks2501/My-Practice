package Practice15July;

import java.util.ArrayList;
import java.util.List;

public class EvenOrOddNumberRelocation {
	public static void main(String[] args) {
		int[] nums = {3, 1, 2, 4, 7, 6};
		int[] output = getEvenOrOddNumberRelocation(nums);
		for(int result : output) {
		System.out.println(result);
		}
	}

	private static int[] getEvenOrOddNumberRelocation(int[] nums) {
		List<Integer> result = new ArrayList<>();
		for(int numbers:nums) {
			if(numbers%2==0) {
				result.add(numbers);
			}
		}
		
		for(int numbers:nums) {
			if(numbers%2!=0) {
				result.add(numbers);
			}
		}
		int [] output = new int [nums.length];
		for(int i=0;i<nums.length;i++) {
			output[i] = result.get(i);
		}
		return output;
	}
	

}
