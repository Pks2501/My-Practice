package LeetPractice02062025;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class TransactionMain {
	public static void main(String[] args) {
		List<Transaction> transactions = Arrays.asList(
			    new Transaction("C001", 4500.0),
			    new Transaction("C002", 6000.0),
			    new Transaction("C001", 7000.0),
			    new Transaction("C003", 12000.0),
			    new Transaction("C002", 5000.0)
			);
		
		Set<String> output = getCustomerIds(transactions);
		System.out.println(output);
		
	}

	private static Set<String> getCustomerIds(List<Transaction> transactions) {
		return transactions.stream()
				.collect(Collectors.groupingBy(
						Transaction::getCustomerId,
						Collectors.summingDouble(Transaction::getAmount)
						))
				.entrySet().stream()
				.filter(entry -> entry.getValue()>10000)
				.map(Map.Entry::getKey)
				.collect(Collectors.toSet());
				
				
	}


}
