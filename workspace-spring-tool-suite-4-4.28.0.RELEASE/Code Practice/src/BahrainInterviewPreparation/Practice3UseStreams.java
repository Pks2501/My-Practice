package BahrainInterviewPreparation;

import java.util.Set;
import java.util.stream.Collectors;

public class Practice3UseStreams {
	
	private static final Set<Character> VOWEL_SET = Set.of('a','e','i','o','u');
	
	
	public static void main(String[] args) {
		
		String input = "Hello, Java! 123@#";
		
		String vowels = input.chars()
				.mapToObj(ch -> (char) ch)
				.filter(ch -> Character.isLetter(ch))
				.filter(ch -> VOWEL_SET.contains(Character.toLowerCase(ch)))
				.map(String::valueOf)
				.collect(Collectors.joining());
		
		String consonants = input.chars()
				.mapToObj(ch -> (char) ch)
				.filter(ch -> Character.isLetter(ch))
				.filter(ch -> !VOWEL_SET.contains(Character.toLowerCase(ch)))
				.map(String::valueOf)
				.collect(Collectors.joining());
		
		System.out.println("Input String : " + input);
		System.out.println("Total Vowels : " + vowels);
		System.out.println("Total Consonants : " + consonants);
		
	}

}
