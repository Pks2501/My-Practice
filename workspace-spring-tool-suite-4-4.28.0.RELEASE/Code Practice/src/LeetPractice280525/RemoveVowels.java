package LeetPractice280525;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class RemoveVowels {
	public static void main(String[] args) {
		List<String> fruits = Arrays.asList("apple", "banana", "grape", "orange");
		Set<Character> vowels = Set.of('a','e','i','o','u');
		List<String> output = getRemoveVowels(fruits,vowels);
		System.out.println(output);
	}

	private static List<String> getRemoveVowels(List<String> fruits,Set<Character> vowels) {
		return fruits.stream()
				.map(word -> word.chars()
						.mapToObj(c -> (char) c)
						.filter(c -> !vowels.contains(Character.toLowerCase(c)))
						.map(String:: valueOf)
						.collect(Collectors.joining()))
				.collect(Collectors.toList());
	}

}
