package LeetPractice02062025;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class MyPractice2 {
	public static void main(String[] args) {
		List<String> sentences = List.of("Hello world!", "This is a test. Hello again.", "World of Java and Streams.");
		Map<String, Long> result = getPractice2(sentences);
		System.out.println(result);
	}

	private static Map<String, Long> getPractice2(List<String> sentences) {
		return sentences.stream()
				.flatMap(sentence -> Arrays.stream(sentence.split("\\s+")))
				.map(words -> words.replaceAll("[^a-zA-Z]"," "))
				.map(String::toLowerCase)
				.sorted()
				.collect(Collectors.groupingBy(
						Function.identity(),
						Collectors.counting()
						));
	}

}
