package LeetPractice09062025;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class TerminalOperations2 {
	public static void main(String[] args) {
		List<String> reviews = List.of(
			    "Great service and excellent product!",
			    "Superb experience with fast delivery.",
			    "Amazing quality and affordable price."
			);
		  String[] result = getTerminalOperations2(reviews);
		  Arrays.stream(result).forEach(System.out::println);
		System.out.println("Result " + result);
	}

	private static  String[]  getTerminalOperations2(List<String> reviews) {
		return reviews.stream()
				.flatMap(sentence -> Arrays.stream(sentence.toLowerCase().replaceAll("\\p{Punct}", " ").split("\\s+")))
				.filter(words ->  words.length()>=5)
				.distinct()
				.sorted((w1,w2) -> Integer.compare(w2.length(), w1.length())).limit(3).toArray(String[]:: new);
	}

}
