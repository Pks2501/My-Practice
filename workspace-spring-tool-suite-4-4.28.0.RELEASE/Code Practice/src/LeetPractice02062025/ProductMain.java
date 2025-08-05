package LeetPractice02062025;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class ProductMain {
	public static void main(String[] args) {
		List<Product> products = List.of(
			    new Product("Laptop", 1500.0),
			    new Product("Smartphone", 1200.0),
			    new Product("Monitor", 400.0),
			    new Product("Keyboard", 100.0),
			    new Product("Tablet", 800.0)
			);
		
		List<String> result = getExpensiveProducts(products);
		System.out.println(result);
	}

	private static List<String> getExpensiveProducts(List<Product> products) {
		return products.stream()
				.sorted(Comparator.comparing(Product::getPrice))
				.skip(3)
				.map(Product::getName)
				.collect(Collectors.toList());
	}

}
