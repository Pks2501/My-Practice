package Practice23July2025;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FindMostFrequentWord {
	public static void main(String[] args) {
		List<String> paragraphs = List.of(
			    "Java is awesome. Java stream API is powerful.",
			    "Streams help in writing clean Java code. Java Java Java.",
			    "Functional programming is different from OOP. Streams are interesting."
			);
		List<String> frequentWords = getFindMostFrequentWord(paragraphs);
		System.out.println(frequentWords);
	}

	private static List<String> getFindMostFrequentWord(List<String> paragraphs) {
	    return paragraphs.stream()
	            .map(paragraph -> {
	                // Step 1: Split into words, normalize case, filter short words
	                Map<String, Long> wordCounts = Arrays.stream(paragraph.split("\\W+")) // split on non-word characters
	                    .map(String::toLowerCase)
	                    .filter(word -> word.length() > 3)
	                    .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

	                // Step 2: Find the most frequent word in this paragraph
	                return wordCounts.entrySet().stream()
	                    .max(Map.Entry.comparingByValue()) // get entry with max count
	                    .map(Map.Entry::getKey)            // get the word only
	                    .orElse("");                       // fallback if none
	            })
	            .collect(Collectors.toList());
	    }

}
