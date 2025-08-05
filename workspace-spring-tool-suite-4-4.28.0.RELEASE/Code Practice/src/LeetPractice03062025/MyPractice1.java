package LeetPractice03062025;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

public class MyPractice1 {
	public static void main(String[] args) {
		List<String> emails = List.of("sunitha@gmail.com", "bablu@yahoo.com", "john@gmail.com", "test@outlook.com",
				"someone@yahoo.com");
		Set<String> emailSet = Set.of("gmail.com","yahoo.com");
		Map<String,Long> result = getMyPractice1(emails,emailSet);
		System.out.println(result);

	}

	private static Map<String, Long> getMyPractice1(List<String> emails,Set<String> emailSet) {
		return emails.stream()
				.map(email -> email.substring(email.indexOf("@")+1))
				.filter(email -> emailSet.contains(email))
				.collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
	}

}
