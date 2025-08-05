package LeetPractice280525;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class GetUniqueWords {
	public static void main(String[] args) {
		List<String> sentences = List.of(
			    "Hello, world!",
			    "This is a test.",
			    "Hello again; this is fun."
			);
		
		List<String> output = getUniqueWords(sentences);
		System.out.println(output);
	}

	private static List<String> getUniqueWords(List<String> sentences) {
		return sentences.stream()
				.flatMap(sentence -> Arrays.stream(sentence.split("\\s+")))
				.map(word -> word.replaceAll("[^a-zA-Z]", ""))
				.map(String::toLowerCase)
				.filter(word -> !word.isEmpty())
				.distinct()
				.sorted()
				.collect(Collectors.toList());
	}

}
