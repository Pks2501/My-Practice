package LeetPractice280525;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class MapandFlatMapPractice2 {
	public static void main(String[] args) {
		List<String> input = Arrays.asList("Hello World", "Java Streams");
		List<String> output = getmapandFlatMapPractice(input);
		System.out.println(output);
	}

	private static List<String> getmapandFlatMapPractice(List<String> input) {
		return input.stream()
				.flatMap(sentence -> Arrays.stream(sentence.split("\\s+")))
				.collect(Collectors.toList());
	}


}
