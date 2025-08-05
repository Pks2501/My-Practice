package LeetPractice09062025;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class TerminalOperations3 {
	public static void main(String[] args) {
		List<String> names = List.of("Alice", "Bob", "Eve", "Uma", "Oscar", "Charlie");
		Set<Character> vowels = Set.of('a','e','i','o','u');
		List<String> vowelLetters = getTerminalOperations3(names,vowels);
		System.out.println("Vowel Letters : " + vowelLetters);
		vowelLetters.forEach(System.out::println);
		System.out.println("Vowel Letters Length : " + vowelLetters.size());

	}

	private static List<String> getTerminalOperations3(List<String> names, Set<Character> vowels) {
		return names.stream()
				.filter(letter -> !letter.isEmpty() && vowels.contains(Character.toLowerCase(letter.charAt(0))))
				//.map(letter -> letter.toString())
				.collect(Collectors.toList());
	}

}
