import java.util.Map;
import java.util.stream.Collectors;

public class CountOfWords {
	public static void main(String[] args) {
		String str = "india is my country and I love my  country ";
		Map<String, Long> wordsCount = getCountOfWords(str);
		System.out.println("Characters of Word Counts : " + wordsCount);
	}

	private static Map<String, Long> getCountOfWords(String str) {
		return str.chars().mapToObj(ch -> (char) ch)
				.collect(Collectors.groupingBy(ch -> ch.toString(), Collectors.counting()));
	}

}
