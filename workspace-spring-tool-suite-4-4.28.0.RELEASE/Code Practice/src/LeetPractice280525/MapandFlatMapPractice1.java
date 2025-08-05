package LeetPractice280525;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class MapandFlatMapPractice1 {
	public static void main(String[] args) {
		List<String> input = Arrays.asList("java is fun", "streams are powerful");
		List<String> output = getmapandFlatMapPractice(input);
		System.out.println(output);
	}

	private static List<String> getmapandFlatMapPractice(List<String> input) {
		return input.stream()
				.map(sentence -> 
				Arrays.stream(sentence.split("\\s+"))
				.map(word -> word.substring(0,1).toUpperCase() + word.substring(1).toLowerCase())
				.collect(Collectors.joining(" "))).collect(Collectors.toList());
	}

}
