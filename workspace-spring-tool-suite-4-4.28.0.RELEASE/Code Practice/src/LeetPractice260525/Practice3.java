package LeetPractice260525;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Practice3 {
	public static void main(String[] args) {
		List<Product> products = Arrays.asList(
			    new Product("iPhone", "Electronics", 999.99, 50),
			    new Product("Samsung Galaxy", "Electronics", 899.99, 60),
			    new Product("MacBook", "Electronics", 1299.99, 30),
			    new Product("Dell Laptop", "Electronics", 999.99, 40),

			    new Product("Banana", "Groceries", 0.99, 500),
			    new Product("Apple", "Groceries", 1.29, 400),
			    new Product("Milk", "Groceries", 2.49, 300),

			    new Product("Shirt", "Clothing", 29.99, 200),
			    new Product("Jeans", "Clothing", 49.99, 150),
			    new Product("Jacket", "Clothing", 89.99, 100));
		Map<String,ProductCategorySummary> result = getProductSalesInsight(products);
		result.forEach((category,summary) -> 
		System.out.println("Category: " + category + " → " + result));
			    
	}

	private static Map<String, ProductCategorySummary> getProductSalesInsight(List<Product> products) {
		return products.stream()
				.collect(Collectors.groupingBy(
						product -> product.category,
				Collectors.collectingAndThen(Collectors.toList(), productList -> {
					double totalRevenue = productList.stream().mapToDouble(p -> p.price*p.quantitySold).sum();
					String topProductName = productList.stream().max(Comparator.comparingInt(product -> product.quantitySold)).map(product -> product.name).orElse("N/A");
					
					return new ProductCategorySummary(totalRevenue, topProductName);
			
		})));
	}

}
