package Practice15July;

import java.util.Arrays;
import java.util.Comparator;

public class SumOfTwoProducts {
	public static void main(String[] args) {
		int [] input = {5, 2, 9, 7, 4};
		getSumOfTwoProducts(input);
	}

	private static void getSumOfTwoProducts(int[] input) {
		int largestElement = Arrays.stream(input).boxed().distinct().sorted(Comparator.reverseOrder()).findFirst().orElseThrow();
		System.out.println("LargestElement :" + largestElement);
		int SecondlargestElement = Arrays.stream(input).boxed().distinct().sorted(Comparator.reverseOrder()).skip(1).findFirst().orElseThrow();
		System.out.println("Second LargestElement :" + SecondlargestElement);
		
		int sumOfProduct = largestElement*SecondlargestElement;
		System.out.println("Sum of Product :" + sumOfProduct);
	}

}
