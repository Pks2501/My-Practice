package LeetPractice03062025;

import java.util.Arrays;
import java.util.List;

public class TotalCountOfWords {
	public static void main(String[] args) {
		List<String> sentences = List.of("Java streams are cool", "Practice makes perfect",
				"Streams process collections efficiently");
		 getTotalCountOfWords(sentences);
	}

	private static void getTotalCountOfWords(List<String> sentences) {
		 sentences.stream()
				.flatMap(sentence -> Arrays.stream(sentence.split("\\s+")))
				.map(words -> words.length())
				.forEach(System.out::println);
	}
}