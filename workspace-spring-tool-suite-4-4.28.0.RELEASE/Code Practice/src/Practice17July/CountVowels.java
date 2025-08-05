package Practice17July;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class CountVowels {
	public static void main(String[] args) {
		List<String> input = List.of(
			    "Hello World",
			    "Java Streams are powerful",
			    "Practice makes perfect"
			);
		Map<Character,Long> result = getCountVowels(input);
		result.forEach((Character,Long) ->
		System.out.println("Character " + Character + " → " + Long + " Long"));
	}

	private static Map<Character, Long> getCountVowels(List<String> input) {
		Set<Character> vowels = Set.of('a','e','i','o','u');
		return input.stream()
				.flatMap(words -> words.toLowerCase().chars()
						.mapToObj(ch -> (char) ch))
				.filter(ch -> vowels.contains(ch)).collect(Collectors.groupingBy(ch -> ch,LinkedHashMap::new,Collectors.counting()));
	}

}
