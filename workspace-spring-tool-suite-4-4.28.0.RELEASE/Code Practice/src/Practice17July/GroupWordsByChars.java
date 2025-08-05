package Practice17July;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class GroupWordsByChars {
	public static void main(String[] args) {
		List<String> input = Arrays.asList("Apple", "  Avocado", "banana", "Berry", "blueberry", "  ", null, "cherry");
		Map<Character,List<String>> result = getGroupWordsByChars(input);
		result.forEach((Character,Long) ->
		System.out.println("Length " + Character + " → " + Long));

	}

	private static Map<Character, List<String>> getGroupWordsByChars(List<String> input) {
		return input.stream()
				.filter(words -> words!=null&& !words.trim().isEmpty())
				.map(ch -> ch.toLowerCase())
				.collect(Collectors.groupingBy(ch -> ch.charAt(0),LinkedHashMap::new,Collectors.toList()));
	}

}
