package Practice240525;

import java.util.Arrays;
import java.util.List;

public class StreamExecrcise1 {
	
	public static void main(String[] args) {
		List<Integer> numbers = Arrays.asList(1,2,3,4,5);
		System.out.println(SumOfEvenNumbers(numbers));
	}

	private static int SumOfEvenNumbers(List<Integer> numbers) {
		return numbers.stream().filter(n -> n % 2 ==0)
				.map(n -> n *n).mapToInt(Integer :: intValue)
				.sum();
	}

}
