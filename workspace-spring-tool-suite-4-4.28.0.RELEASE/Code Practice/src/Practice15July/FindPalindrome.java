package Practice15July;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FindPalindrome {
	public static void main(String[] args) {
		List<String> words = Arrays.asList("level", "world", "radar", "java", "madam", "hello");
		List<String> output = getFindPalindrome(words);
		System.out.println("Final OutPut : " + output);

	}

	private static List<String> getFindPalindrome(List<String> words) {
		return words.stream().filter(word -> word.charAt(0)==word.charAt(word.length()-1)).sorted().collect(Collectors.toList());
	}
}
