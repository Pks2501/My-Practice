package LeetPractice09062025;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class TerminalOperations6 {
	public static void main(String[] args) {
		List<Product> products = List.of(
			    new Product("iPhone", "Electronics", 999.99),
			    new Product("Samsung TV", "Electronics", 1299.99),
			    new Product("Banana", "Grocery", 0.99),
			    new Product("Milk", "Grocery", 1.49),
			    new Product("Sofa", "Furniture", 550.00),
			    new Product("Chair", "Furniture", 150.00)
			);
		Map<String, List<String>> result = getTerminalOperations6(products);
		System.out.println(result);
	}

	private static Map<String, List<String>> getTerminalOperations6(List<Product> products) {
		return products.stream().collect(Collectors.groupingBy(Product::getCategory,Collectors.mapping(Product::getName, Collectors.toList())));
	}
	

}
