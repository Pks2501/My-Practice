package StartPractice11072025;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Transaction1Main {
	public static void main(String[] args) {
		List<Transaction1> transactions = List.of(new Transaction1("C001", "CREDIT", 1000.0, LocalDate.now().minusDays(10)),
				new Transaction1("C001", "DEBIT", 500.0, LocalDate.now().minusDays(5)),
				new Transaction1("C001", "CREDIT", 700.0, LocalDate.now().minusDays(40)), // should be excluded
				new Transaction1("C002", "DEBIT", 300.0, LocalDate.now().minusDays(20)),
				new Transaction1("C002", "CREDIT", 900.0, LocalDate.now().minusDays(15)),
				new Transaction1("C003", "DEBIT", 200.0, LocalDate.now().minusDays(3)),
				new Transaction1("C003", "CREDIT", 800.0, LocalDate.now().minusDays(1)));
		Map<String, Map<String, Double>> output = getTransaction1Main(transactions);
		System.out.println(output);
		
	}

	private static Map<String, Map<String, Double>> getTransaction1Main(List<Transaction1> transactions) {
		return transactions.stream().filter(trDate->trDate.getTransactionDate().isAfter(LocalDate.now().minusDays(30)))
				.collect(Collectors.groupingBy(Transaction1::getCustomerId,Collectors.groupingBy(Transaction1::getTransactionType,Collectors.summingDouble(Transaction1::getAmount))));
	}


}
