package MalaysianHackerRank;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class WordFrequencyAnalyzer {
	public static void main(String[] args) {
		 List<String> paragraphs = Arrays.asList(
		            "Java is a class-based, object-oriented programming language.",
		            "Java is designed to have as few implementation dependencies as possible.",
		            "It is a general-purpose programming language intended to let application developers write once, run anywhere."
		        );
		 int topN = 5;
		 List<String> result = getTopNFrequentWords(paragraphs, topN);
		 System.out.println(result);
	}

	private static List<String> getTopNFrequentWords(List<String> paragraphs, int topN) {
		Map<String, Integer> wordCount = paragraphs.stream()
				.flatMap(paragraph -> Arrays.stream(paragraph.toLowerCase().replaceAll("\\p{Punct}", "")
						.split("\\s+"))).filter(word -> !word.isEmpty()).collect(Collectors.toMap(word -> word, word -> 1,Integer::sum));
		return paragraphs;
	}

}
