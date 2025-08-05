package Practice15July;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class SumOfEvenNumbers {
	public static void main(String[] args) {
		int[] nums = {3, 6, 2, 9, 8, 5};
		getSumOfEvenNumbers(nums);
	}

	private static void getSumOfEvenNumbers(int[] nums) {
		List<Integer> result = new ArrayList<>();
		for(int n : nums) {
			if(n%2==0) {
				result.add(n);
			}
		}
		
		System.out.println("Get Even Number :" + result);
		
		int sum = 0;
		for(int num:result) {
			sum=sum+num;
		}
		System.out.println("Sum Of Even Elements :" + sum);
		
	}

}
