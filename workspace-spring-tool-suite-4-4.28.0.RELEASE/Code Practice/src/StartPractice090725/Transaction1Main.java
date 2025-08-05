package StartPractice090725;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Transaction1Main {
	public static void main(String[] args) {
		List<Transaction1> transactions = List.of(
			    new Transaction1("C001", 250.0, LocalDate.now().minusDays(10)),
			    new Transaction1("C002", 300.0, LocalDate.now().minusDays(20)),
			    new Transaction1("C001", 150.0, LocalDate.now().minusDays(5)),
			    new Transaction1("C003", 500.0, LocalDate.now().minusDays(70)),  // Outside 60 days
			    new Transaction1("C002", 100.0, LocalDate.now().minusDays(15)),
			    new Transaction1("C002", 120.0, LocalDate.now().minusDays(7)),
			    new Transaction1("C001", 200.0, LocalDate.now().minusDays(40)),
			    new Transaction1("C003", 50.0, LocalDate.now().minusDays(3)),
			    new Transaction1("C001", 90.0, LocalDate.now().minusDays(2)));
		
		Map<String,Long> output = getTransaction1Main(transactions);
		System.out.println(output);
	}

	private static Map<String, Long> getTransaction1Main(List<Transaction1> transactions) {
		return transactions.stream().filter(tr -> tr.getTransactionDate().isAfter(LocalDate.now().minusDays(60))).collect(Collectors.groupingBy(Transaction1::getCustomerId,Collectors.counting()));
	}

	
}
