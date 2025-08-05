package Practice17July;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FrequencyCountOfChars {
	public static void main(String[] args) {
		List<String> words = Arrays.asList("Apple", "Banana", "Grape");
		Map<Character, Long> result = getFrequencyCountOfChars(words);
		System.out.println(result);
	}

	private static Map<Character, Long> getFrequencyCountOfChars(List<String> words) {
		return words.stream()
				.flatMap(ch -> ch.toLowerCase().chars().mapToObj(c -> (char) c)).filter(ch -> Character.isLetter(ch)).collect(Collectors.groupingBy(ch -> ch,LinkedHashMap::new,Collectors.counting()));
	}

}
