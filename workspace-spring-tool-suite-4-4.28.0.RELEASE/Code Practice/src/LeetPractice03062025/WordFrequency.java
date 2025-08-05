package LeetPractice03062025;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class WordFrequency {
	public static void main(String[] args) {
		List<String> paragraphs = List.of(
				  "Java streams are powerful.",
				  "Streams simplify data processing. Java rocks!",
				  "Java is versatile."
				);
		Map<String,Long> result = getWordFrequency(paragraphs);
		System.out.println(result);
	}

	private static Map<String, Long> getWordFrequency(List<String> paragraphs) {
		return  paragraphs.stream()
				.flatMap(paragraph -> Arrays.stream(paragraph.split("\\s+")))
	            .map(word -> word.replaceAll("[^a-zA-Z]", "").toLowerCase()) // clean punctuation, normalize case
	            .filter(word -> !word.isEmpty()) // remove empty words after cleaning
	            .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
	}

}
