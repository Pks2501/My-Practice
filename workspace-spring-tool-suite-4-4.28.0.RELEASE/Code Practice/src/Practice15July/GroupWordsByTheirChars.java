package Practice15July;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class GroupWordsByTheirChars {
	public static void main(String[] args) {
		List<String> words = Arrays.asList("apple", "ant", "ball", "bat", "cat", "cab");
		Map<Character, List<String>> result = getGroupWordsByTheirChars(words);
		System.out.println("Final Result : " + result);

	}

	private static Map<Character, List<String>> getGroupWordsByTheirChars(List<String> words) {
		return words.stream().collect(Collectors.groupingBy(word -> word.toLowerCase().charAt(0),Collectors.toList()));
			
	}

}
