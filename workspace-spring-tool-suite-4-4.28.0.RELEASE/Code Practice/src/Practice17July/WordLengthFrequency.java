package Practice17July;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class WordLengthFrequency {
	public static void main(String[] args) {
		List<String> input = Arrays.asList("apple", "banana", "pear", "kiwi", "fig", "  ", null, "grape");
		Map<Integer, Long> result = getWordLengthFrequency(input);
	    System.out.println("Word length counts:");
        result.forEach((length, count) -> 
            System.out.println("Length " + length + " → " + count + " words"));
	}

	private static Map<Integer, Long> getWordLengthFrequency(List<String> input) {
		return input.stream().filter(word -> word!=null && !word.trim().isEmpty())
				.map(word -> word.trim().toLowerCase())
				 //.map(String::trim)
				.collect(Collectors.groupingBy(word -> word.length(),LinkedHashMap::new,Collectors.counting()));
	}

}
