package LeetPractice03062025;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class MyPractice2 {
	public static void main(String[] args) {
		List<String> sentences = List.of(
			    "Java streams are powerful and flexible!",
			    "Functional programming in Java is concise.",
			    "Streams can be used to process data elegantly."
			);
		List<String> result = getPractice2(sentences);
		System.out.println(result);
	}

	private static List<String> getPractice2(List<String> sentences) {
		return sentences.stream()
				.flatMap(sentence -> Arrays.stream(sentence.toLowerCase().split("\\s+")))
				.peek(sentence -> System.out.println("After flatMap words will be : " + sentence))
				.map(sentence -> sentence.replaceAll("[^a-zA-Z]", " "))
				.distinct()
				.sorted(Comparator.comparingInt(String::length).reversed())			
				.limit(3)
				.collect(Collectors.toList());
			
	}

}
