package LeetPractice02062025;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class MyPractice1 {
	public static void main(String[] args) {
		List<String> emails = List.of("alice@gmail.com", "bob@yahoo.com", "carol@gmail.com", "dave@outlook.com", "eve@",
				"frank@outlook.com", "invalid-email");
		Map<String, List<String>> groupEmails = getMyPractice1(emails);
		System.out.println(groupEmails);
	}

	private static Map<String, List<String>> getMyPractice1(List<String> emails) {
		return emails.stream()
				.filter(email -> email.contains("@") && email.indexOf("@") < email.length() - 1)
				.collect(
						Collectors.groupingBy(email -> email.substring(email.indexOf("@") + 1), Collectors.toList()));
	}

}
