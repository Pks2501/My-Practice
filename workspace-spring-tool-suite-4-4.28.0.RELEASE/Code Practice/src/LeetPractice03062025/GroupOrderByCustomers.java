package LeetPractice03062025;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class GroupOrderByCustomers {
	public static void main(String[] args) {

		List<Order> orders = List.of(
			    new Order(1, 101, 150.50),
			    new Order(2, 102, 250.00),
			    new Order(3, 101, 100.25),
			    new Order(4, 103, 75.00),
			    new Order(5, 102, 50.00),
			    new Order(6, 104, 300.00),
			    new Order(7, 103, 25.00)
			);
		List<Map<String, Object>> result = getGroupOrderByCustomers(orders);
		System.out.println(result);
		
	}

	private static List<Map<String, Object>> getGroupOrderByCustomers(List<Order> orders) {
	Map<Integer,Double> customerTotal = orders.stream()
			.collect(Collectors.groupingBy(
					Order::getCustomerId,Collectors.summingDouble(Order::getAmount)));
	
	return customerTotal.entrySet().stream()
			.map(entry -> {
		Map<String,Object> map = new HashMap<>();
		map.put("customerId", entry.getKey());
		map.put("totalSpent", entry.getValue());
		return map;
		
	})
			.sorted((a, b) -> Double.compare((Double) b.get("totalSpent"), (Double) a.get("totalSpent")))
            .collect(Collectors.toList());
	}

}
