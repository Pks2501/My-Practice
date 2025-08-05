package LeetPractice270525;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class TransactionMain {
	
	public static void main(String[] args) {
		List<Transaction> transactions = List.of(
			    new Transaction("Alice", "New York", 2021, 1500.0),
			    new Transaction("Bob", "London", 2019, 2300.0),
			    new Transaction("Charlie", "New York", 2020, 1200.0),
			    new Transaction("David", "London", 2021, 2500.0),
			    new Transaction("Eve", "Paris", 2022, 1800.0),
			    new Transaction("Frank", "Paris", 2018, 900.0),
			    new Transaction("Grace", "New York", 2023, 3000.0));
		
		Map<String,Double> transactionCounts = getHighestTransactionValue(transactions);
		transactionCounts.forEach((city, value) ->
         System.out.println(city + " -> Highest Transaction: $" + value));
		
	}

	private static Map<String, Double> getHighestTransactionValue(List<Transaction> transactions) {
		if(transactions==null|| transactions.isEmpty()) {
			throw new ArithmeticException("Transactions must not be empty");
		}
		return transactions.stream()
				.filter(transaction -> transaction.getValue() >=2020)
				.collect(Collectors.groupingBy(
						Transaction :: getCity,
				Collectors.collectingAndThen(
						Collectors.maxBy(Comparator.comparingDouble(Transaction:: getValue)),
						opt -> opt.map(Transaction::getValue).orElse(0.0)
						)
				));
	}

}
