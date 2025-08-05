package StartPractice11072025;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class OrderMain {
	public static void main(String[] args) {
		List<Order> orders = Arrays.asList(
				new Order("O1", "C1", LocalDate.now().minusDays(10),
						Arrays.asList(new Item("I1", "Laptop", 1, 1000.0), new Item("I2", "Mouse", 2, 25.0))),
				new Order("O2", "C2", LocalDate.now().minusDays(40), Arrays.asList(new Item("I3", "Phone", 1, 800.0))),
				new Order("O3", "C1", LocalDate.now().minusDays(95),
						Arrays.asList(new Item("I4", "Monitor", 1, 200.0))),
				new Order("O4", "C3", LocalDate.now().minusDays(20),
						Arrays.asList(new Item("I5", "Keyboard", 1, 45.0), new Item("I6", "Headset", 1, 75.0))),
				new Order("O5", "C2", LocalDate.now().minusDays(15),
						Arrays.asList(new Item("I7", "Tablet", 2, 300.0))));
		Map<String,Double> result = getOrderMain(orders);
		System.out.println(orders);
	}

	private static Map<String, Double> getOrderMain(List<Order> orders) {
		return orders.stream().filter(trDate -> trDate.getOrderDate().isAfter(LocalDate.now().minusDays(90))).collect(Collectors.groupingBy(Order::getCustomerId,Collectors.summingDouble(order -> order.getItems().stream().mapToDouble(item -> item.getPrice() * item.getQuantity())
                .sum())))
				;
	}

}
