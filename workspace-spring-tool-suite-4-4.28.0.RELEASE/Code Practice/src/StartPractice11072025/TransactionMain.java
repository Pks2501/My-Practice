package StartPractice11072025;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class TransactionMain {
	public static void main(String[] args) {
		List<Transaction> transactions = List.of(new Transaction("C001", 1500.0, LocalDate.now().minusDays(20)),
				new Transaction("C002", 1000.0, LocalDate.now().minusDays(10)),
				new Transaction("C001", 500.0, LocalDate.now().minusDays(50)),
				new Transaction("C003", 3000.0, LocalDate.now().minusDays(85)),
				new Transaction("C002", 700.0, LocalDate.now().minusDays(100)), // should be ignored
				new Transaction("C003", 1000.0, LocalDate.now().minusDays(5)));

		Map<String, Double> output = getTransactionMain(transactions);
		System.out.println(output);
	}

	private static Map<String, Double> getTransactionMain(List<Transaction> transactions) {
		return transactions.stream().filter(trdate->trdate.getTransactionDate().isAfter(LocalDate.now().minusDays(60))).collect(Collectors.groupingBy(Transaction::getCustomerId,Collectors.summingDouble(Transaction::getAmount)));
	}

}
