package LeetPractice02062025;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class UniqueFirstNames {
	
	public static void main(String[] args) {
		List<String> input = Arrays.asList("John Smith", "Jane Doe", "John Doe");
		List<String> result = getUniqueFirstNames(input);
		System.out.println(result);
	}

	private static List<String> getUniqueFirstNames(List<String> input) {
		return input.stream()
				.map(sentence -> sentence.split(" ")[0])
				.distinct()
				.sorted()
				.collect(Collectors.toList());
	}

}
