package LeetPractice05062025;

import java.util.Arrays;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class GetWordOccurences {
	public static void main(String[] args) {
		 List<String> paragraphs = List.of(
	                "Hello world! This is a test.",
	                "This test is only a test.",
	                "In case of an actual emergency..."
	        );

	        Map<String, Long> wordCount = getWordOccurrences(paragraphs);
	        System.out.println(wordCount);
	}

	private static Map<String, Long> getWordOccurrences(List<String> paragraphs) {
		Map<String,Long> wordFreq =  paragraphs.stream()
				.flatMap(paragraph ->Arrays.stream(paragraph.toLowerCase()
						.replaceAll("\\p{Punct}", " ").split("\\s+")))
				.collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
		
		return wordFreq.entrySet()
				.stream()
				.sorted(Map.Entry.<String, Long>comparingByValue(Comparator.reverseOrder()))
				.collect(Collectors.toMap(
						Map.Entry::getKey, 
						Map.Entry::getValue,
						(e1, e2) -> e1, 
						LinkedHashMap::new
						));
	}

}
