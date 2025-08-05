package LeetPractice02062025;

import java.util.Arrays;
import java.util.List;
import java.util.Set;

public class TotalCountOfWords {
	public static void main(String[] args) {
		List<String> input = Arrays.asList("Java is powerful", "Streams and lambdas");
		Set<String> stopWords = Set.of("and", "the", "is");
		long result = getTotalCountOfWords(input,stopWords);
		System.out.println(result);
	}

	private static long getTotalCountOfWords(List<String> input, Set<String> stopWords) {
		return input.stream()
				.flatMap(sentence -> Arrays.stream(sentence.toLowerCase()
						.split("\\s+")))
				.filter(sentence -> !stopWords.contains(sentence))
				.count();
	}

}
