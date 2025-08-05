package Practice17July;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class RemoveVowels {
	public static void main(String[] args) {
		List<String> input = Arrays.asList("Apple", "Banana", "Cherry", " ", null);
		Map<String, List<Character>> result = getRemoveVowels(input);
		 result.forEach((key, value) -> System.out.println(key + " → " + value));
	}

	private static Map<String, List<Character>> getRemoveVowels(List<String> input) {
		   Set<Character> vowels = Set.of('a', 'e', 'i', 'o', 'u');

		    return input.stream()
		            .filter(word -> word != null && !word.trim().isEmpty())
		            .flatMap(word -> word.toLowerCase()
		                                 .chars()
		                                 .mapToObj(ch -> (char) ch))
		            .filter(Character::isLetter)
		            .collect(Collectors.groupingBy(
		                    ch -> vowels.contains(ch) ? "vowels" : "consonants",
		                    LinkedHashMap::new,
		                    Collectors.toList()
		            ));
	}

}
