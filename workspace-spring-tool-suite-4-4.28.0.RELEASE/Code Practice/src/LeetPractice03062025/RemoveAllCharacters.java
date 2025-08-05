package LeetPractice03062025;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class RemoveAllCharacters {
	public static void main(String[] args) {
		String input = "sunithaa bablu";
		String output = removeAllDuplicateChars(input);
		System.out.println(output);
	}

	private static String removeAllDuplicateChars(String input) { 
		Map<Character, Long> frequencyCounts = input.chars()
				.mapToObj(c -> (char) c)
				//.filter(c -> !Character.isWhitespace(c))
				.collect(Collectors.groupingBy(
						Function.identity(),Collectors.counting()));
		
		return input.chars()
				.mapToObj(c -> (char) c)
				.filter(c -> frequencyCounts.get(c) ==1)
				.map(c -> c.toString())
				.collect(Collectors.joining());
	}

}
