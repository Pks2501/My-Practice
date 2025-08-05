package Practice240525;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StreamPractice6 {
	public static void main(String[] args) {
		List<Integer> numbers = Arrays.asList(10,20,50,44,88,56,47);
		List<Integer> result = getOddNumbers(numbers);
		System.out.println(result);
	}

	private static List<Integer> getOddNumbers(List<Integer> numbers) {
		return numbers.stream().filter(num -> num%2!=0).map(num ->num*num).collect(Collectors.toList());
	}

}
