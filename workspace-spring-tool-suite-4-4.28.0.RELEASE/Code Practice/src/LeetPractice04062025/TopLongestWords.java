package LeetPractice04062025;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class TopLongestWords {
	public static void main(String[] args) {
		List<String> paragraphs = List.of(
			    "Java streams are extremely powerful and flexible.",
			    "They simplify data processing in Java!",
			    "Streams help write clean and concise code."
			);
		List<String> result = getTopLongestWords(paragraphs);
		System.out.println(result);
	}

	private static List<String> getTopLongestWords(List<String> paragraphs) {
		return paragraphs.stream()
				.flatMap(paragraph -> Arrays.stream(paragraph.toLowerCase()
						.replaceAll("\\p{Punct}"," ").split("\\s+")))
				.distinct().sorted(Comparator.comparingInt(String :: length).reversed()).limit(3).collect(Collectors.toList());
	}

}
