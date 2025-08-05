package LeetPractice02062025;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class RemoveAllVowels1 {
	public static void main(String[] args) {
		List<String> input = Arrays.asList("apple", "orange", "banana");
		Set<Character> vowels = Set.of('a','e','i','o','u');
		List<String> result = removeVowels(input,vowels);
		System.out.println(result);
		
		
	}

	private static List<String> removeVowels(List<String> input,Set<Character> vowels) {
		return input.stream()
				.map(words -> words.chars()
						.mapToObj(c -> (char) c)
						.filter(c -> !vowels.contains(Character.toLowerCase(c)))
				.map(String :: valueOf)
				.collect(Collectors.joining()).toUpperCase()).collect(Collectors.toList());
	}


}
