package LeetPractice02062025;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class ExtractDomainNames {
	public static void main(String[] args) {
		List<String> input = Arrays.asList("user1@gmail.com", "admin@yahoo.com", "user2@gmail.com");
		List<String> output = getExtractDomainNames(input);
		System.out.println(output);

	}

	private static List<String> getExtractDomainNames(List<String> input) {
		return input.stream()
				.map(sentence -> sentence.substring(sentence.indexOf("@") + 1))
				.distinct()
				.collect(Collectors.toList());
	}

}
