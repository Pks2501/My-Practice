package LeetPractice03062025;

import java.util.stream.Collectors;

public class BabluPractice1 {
	public static void main(String[] args) {
		String input = "sunithaa bablu";
		String output = removeDuplicateChars(input);
		System.out.println(output);
	}

	private static String removeDuplicateChars(String input) {
		return input.chars()
				.mapToObj(c -> (char) c)
				.distinct()
				.map(c -> c.toString())
				.collect(Collectors.joining());
	}

}
