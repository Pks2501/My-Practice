package BahrainInterviewPreparation;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class Practice1 {
	
	private static final Set<Character> VOWEL_SET = Set.of('a','e','i','o','u');
	
	public static void main(String[] args) {
		String input = "Hello, World! 123";
		int vowelCount = 0;
		int consonantCount = 0;
		Set<Character> uniqueVowels = new TreeSet<>();
		
		for(char character : input.toCharArray()) {
			if(Character.isLetter(character)) {
				char lowerCaseChar = Character.toLowerCase(character);
				if(VOWEL_SET.contains(lowerCaseChar)) {
					vowelCount++;
					uniqueVowels.add(lowerCaseChar);
				}else {
					consonantCount++;
					//uniqueVowels.add(lowerCaseChar);
				}
			}
		}
		System.out.println("Input String : " + input);
		System.out.println("Total Vowels : " + vowelCount);
		System.out.println("Total Consonants : " + consonantCount);
		System.out.println("UniqueVowelCounts : " + uniqueVowels);
		 
	}

}
