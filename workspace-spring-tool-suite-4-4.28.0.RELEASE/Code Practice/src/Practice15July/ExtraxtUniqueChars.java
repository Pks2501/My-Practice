package Practice15July;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class ExtraxtUniqueChars {
	public static void main(String[] args) {
		List<String> words = Arrays.asList("apple", "banana", "cherry");
		List<Character> result = getExtraxtUniqueChars(words);
		System.out.println("Final Result : " + result);

	}

	private static List<Character> getExtraxtUniqueChars(List<String> words) {
		return words.stream().flatMap(c -> c.chars().mapToObj(word -> (char) word).map(word -> Character.toLowerCase(word))).distinct().sorted().collect(Collectors.toList());
	}
}
 