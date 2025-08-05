package LeetPractice04062025;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class GroupDomainOccurences {
	public static void main(String[] args) {
		List<String> emails = List.of("bob@gmail.com", "alice@yahoo.com", "eve@gmail.com", "john@outlook.com");
		Map<String, Long> result = getGroupDomainOccurences(emails);
		 System.out.println("{");
		result.forEach((domain,count) -> {
            System.out.println("  \"" + domain + "\" -> " + count + ",");
		});
		System.out.println("}");
		
	}

	private static Map<String, Long> getGroupDomainOccurences(List<String> emails) {
		return emails.stream().map(email -> email.substring(email.indexOf("@") + 1))
				.collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
		// .entrySet()
		// .stream()

		;
	}

}
