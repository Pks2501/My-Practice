package LeetPractice03062025;

import java.util.Set;
import java.util.stream.Collectors;

public class RemoveConsanants {
	public static void main(String[] args) {
		String input = "dhakshayani";
		Set<Character> vowels = Set.of('a','e','i','o','u');
		String output = removeVowels(input,vowels);
		System.out.println(output);
		
	}

	private static String removeVowels(String input, Set<Character> vowels) {
		return input.chars()
				.mapToObj(c -> (char) c)
				.map(c -> Character.toLowerCase(c))
				.filter(c -> !vowels.contains(c))
				.map(c -> c.toString())
				.collect(Collectors.joining());
	}

}
