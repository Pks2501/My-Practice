package StartPractice090725;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class OrderMain {
	public static void main(String[] args) {
		List<Order> orders = Arrays.asList(
			    new Order("O001", "C001", 500.0, LocalDate.now().minusDays(10)),
			    new Order("O002", "C002", 1200.0, LocalDate.now().minusDays(5)),
			    new Order("O003", "C001", 700.0, LocalDate.now().minusDays(3)),
			    new Order("O004", "C003", 300.0, LocalDate.now().minusDays(1)),
			    new Order("O005", "C002", 800.0, LocalDate.now().minusDays(2))
			);
		Map<String,Double> output = getOrderMain(orders);
	}

	private static Map<String, Double> getOrderMain(List<Order> orders) {
		return orders.stream().collect(Collectors.groupingBy(Order::getCustomerId,Collectors.collectingAndThen(null, null)));
	}

}
