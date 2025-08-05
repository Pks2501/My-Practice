package LeetPractice09062025;

import java.util.List;
import java.util.stream.Collectors;

public class TerminalOperations1 {
	public static void main(String[] args) {
		List<String> emails = List.of("john@me.com", "sara@gmail.com", "user@qq.com");
		List<String> mailCounts = getTerminalOperations1(emails);
		System.out.println("Mail Counts---> " + mailCounts);
		mailCounts.forEach(System.out::println);
		System.out.println("Mail Counts Size---> " + mailCounts.size());
		System.gc();
	}

	private static List<String> getTerminalOperations1(List<String> emails) {
		return emails.stream().filter(email -> {
			String domain = email.substring(email.indexOf("@")+1);
			String domainName = domain.replace(".com", " ");
			 
			return domainName.length()<=5;
		})
				.collect(Collectors.toList());
		
	}

}
