package Practice15July;

import java.util.Arrays;

public class IntegerAverage {
	public static void main(String[] args) {
		int [] input = {3, 5, 8, 10, 2};
		getIntegerAverage(input);
	
 	}

	private static void getIntegerAverage(int [] input) {
		Long output = Arrays.stream(input).boxed().count();
		System.out.println("Final Output :" + output);
		int sum = 0;
		for(int i:input) {
			sum=sum+i;
		}
		System.out.println("Sum Of Integers :" + sum);
		double average = (double)sum/output;
		
		System.out.println("Final Result :" + average);
		
	}

}
