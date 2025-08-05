package LeetPractice04062025;

import java.util.Arrays;
import java.util.List;

public class FilterCountUniqueWords {
	public static void main(String[] args) {
		List<String> sentences = List.of("Java is fun.", "Streams are powerful and fun.", "Fun with Java Streams!");
		Long counts = getFilterCountUniqueWords(sentences);
		System.out.println(counts);
	}

	private static Long getFilterCountUniqueWords(List<String> sentences) {
		return sentences.stream()
				// .map(sentence -> sentence.matches("\\d+"))
				.flatMap(sentence -> Arrays.stream(sentence.toLowerCase().replaceAll("\\p{Punct}", "").split("\\s+")))
				.distinct().count();
	}

}
