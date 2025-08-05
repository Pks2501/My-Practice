package LeetPractice04062025;

import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

public class MostFrequentCharacter {
	public static void main(String[] args) {
		String input = "hello java stream";
		 Optional<Map.Entry<Character, Long>> output = getMostFrequentCharacter(input);
		 output.ifPresent(entry ->
		 System.out.println("Character '" + entry.getKey() +
                 "' appears the most (" + entry.getValue() + " times)."));
	}

	private static  Optional<Map.Entry<Character, Long>> getMostFrequentCharacter(String input) {
		return  input.chars()			
				.filter(c -> !Character.isWhitespace(c))
				.mapToObj(c -> (char) c)
				.collect(Collectors.groupingBy(Function.identity(),Collectors.counting()
						))
				.entrySet()
				.stream()
				.max(Map.Entry.comparingByValue())
				
				;
	}

}
