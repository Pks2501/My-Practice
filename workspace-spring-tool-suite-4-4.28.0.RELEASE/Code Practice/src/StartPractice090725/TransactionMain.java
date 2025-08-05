package StartPractice090725;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class TransactionMain {
	public static void main(String[] args) {
		List<Transaction> transactions = List.of(
			    new Transaction("T001", "C001", 1500.0, LocalDate.now().minusDays(10)),
			    new Transaction("T002", "C002", 2000.0, LocalDate.now().minusDays(5)),
			    new Transaction("T003", "C001", 500.0, LocalDate.now().minusDays(20)),
			    new Transaction("T004", "C003", 3000.0, LocalDate.now().minusDays(15)),
			    new Transaction("T005", "C004", 1000.0, LocalDate.now().minusDays(40)), // older than 30 days
			    new Transaction("T006", "C002", 2500.0, LocalDate.now().minusDays(2)),
			    new Transaction("T007", "C003", 1000.0, LocalDate.now().minusDays(1)),
			    new Transaction("T008", "C001", 700.0, LocalDate.now().minusDays(3)),
			    new Transaction("T009", "C004", 1200.0, LocalDate.now().minusDays(25)),
			    new Transaction("T010", "C005", 4000.0, LocalDate.now().minusDays(8))
			);
		Map<String,Double> output = getTransactionMain(transactions);
		System.out.println(output);
	}

	private static Map<String, Double> getTransactionMain(List<Transaction> transactions) {
		return transactions.stream()
				.filter(tx-> tx.date.isAfter(LocalDate.now().minusDays(30)))
				.collect(Collectors.groupingBy(
						Transaction::getCustomerId,Collectors.summingDouble(Transaction::getAmount)));
	}

}
