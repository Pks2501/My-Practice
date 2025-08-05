package LeetPractice09062025;

import java.util.Arrays;
import java.util.List;

public class TerminalOperations4 {
	public static void main(String[] args) {
		List<String> paragraphs = List.of("Java is powerful.", "Streams simplify data processing.",
				"Java makes code clean and concise.");
		String[] result = getTerminalOperations4(paragraphs);
		Arrays.stream(result).forEach(System.out::println);
	}

	private static String[] getTerminalOperations4(List<String> paragraphs) {
		return paragraphs.stream()
				.flatMap(paragraph -> Arrays.stream(paragraph.toLowerCase().replaceAll("\\p{Punct}", " ").split("\\s+")
						))
				.distinct().toArray(String[]::new);
	}

}
