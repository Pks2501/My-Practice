package BahrainInterviewPreparation;

import java.util.Set;

public class Practice2 {
private static final Set<Character> VOWEL_SET = Set.of('a','e','i','o','u');
	
	public static void main(String[] args) {
		String input = "Hello, World! Java 123 @#";
		StringBuilder vowels1 = new StringBuilder();
		StringBuilder consonants1 = new StringBuilder();
		
		char vowels = 0;
		char consonants = 0;
		//int vowelCount = 0;
		//int consonantCount = 0;
		
		for(char ch :input.toCharArray()) {
			if(Character.isLetter(ch)) {
				char lowerCaseChar = Character.toLowerCase(ch);
				if(VOWEL_SET.contains(lowerCaseChar)) {
					vowels1.append(lowerCaseChar);
				}else {
					consonants1.append(lowerCaseChar);
				}
			}
		}
		
		System.out.println("Input String : " + input);
		System.out.println("Total Vowels : " + vowels1);
		System.out.println("Total Consonants : " + consonants1);
		
		
	}

}
