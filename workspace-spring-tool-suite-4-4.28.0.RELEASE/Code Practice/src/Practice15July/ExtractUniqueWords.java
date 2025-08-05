package Practice15July;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class ExtractUniqueWords {
	public static void main(String[] args) {
		List<String> sentences = Arrays.asList("Hello world", "hello Java world", "Streams are powerful");
		List<String> output = getExtractUniqueWords(sentences);
		System.out.println("Final Result : " + output);
	}

	private static List<String> getExtractUniqueWords(List<String> sentences) {
		return sentences.stream().flatMap(words -> Arrays.stream(words.split("\\s+"))).map(c -> c.toLowerCase()).distinct().sorted().collect(Collectors.toList());
	}

}
 