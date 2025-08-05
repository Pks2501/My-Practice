package LeetPractice02062025;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class ReturnOnlyDigits {
	public static void main(String[] args) {
		List<String> input = List.of("abc", "123", "45xyz", "67");
		List<Integer> output = getReturnOnlyDigits(input);
		System.out.println(output);
	}

	private static List<Integer> getReturnOnlyDigits(List<String> input) {
		return input.stream()
				.filter(sentence -> sentence.matches("\\d+"))
				.map(Integer::parseInt)
				.collect(Collectors.toList());
	}

}
