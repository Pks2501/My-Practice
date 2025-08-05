package LeetPractice02062025;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class SkipLongestString {
	
	public static void main(String[] args) {
		List<String> input = List.of("apple", "orange", "kiwi", "banana", "grape");
		List<String> result = skipOfLongestString(input);
		System.out.println(result);
	}

	private static List<String> skipOfLongestString(List<String> input) {
		return input.stream()
				.sorted(Comparator.comparingInt(String::length).reversed())
				.skip(2)
				.sorted(Comparator.comparingInt(String::length))
				.collect(Collectors.toList());
	}

}
