package Practice17July;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class CountWordOccurences {
	public static void main(String[] args) {
		List<String> input = List.of(
			    "Apple banana apple",
			    "Banana orange",
			    "apple Orange banana"
			);
		Map<String, Long> result = getCountWordOccurences(input);
		result.forEach((Object,Long) -> 
		System.out.println(Object + " → " + Long)
		);
	}

	private static Map<String, Long> getCountWordOccurences(List<String> input) {
		return input.stream()
				.flatMap(words -> Arrays.stream(words.split("\\s+")))
				.map(ch -> ch.trim().toLowerCase()).collect(Collectors.groupingBy(words -> words,LinkedHashMap::new,Collectors.counting()));
	}

}
