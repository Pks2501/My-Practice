package LeetPractice270525;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class SaleCategoryMain {
	public static void main(String[] args) {
		List<Sale> sales = List.of(
			    new Sale("iPhone 14", "Electronics", 10, 999.99),
			    new Sale("Galaxy S22", "Electronics", 8, 899.99),
			    new Sale("MacBook Pro", "Electronics", 5, 1999.99),
			    new Sale("AirPods", "Electronics", 20, 199.99),
			    new Sale("Sofa", "Furniture", 2,499.99),
			    new Sale("Dining Table", "Furniture",1, 799.99),
			    new Sale("Office Chair", "Furniture", 4, 149.99),
			    new Sale("T-shirt", "Clothing", 30, 19.99),
			    new Sale("Jeans", "Clothing", 25, 39.99),
			    new Sale("Sneakers", "Clothing", 15, 89.99)
			);
		
		Map<String,CategorySummary> result = getSaleCategoryMain(sales);
		result.forEach((category,summary) -> System.out.println(category + " -> " + summary));
	}

	private static Map<String, CategorySummary> getSaleCategoryMain(List<Sale> sales) {
		if(sales==null||sales.isEmpty()) {
			throw new IllegalArgumentException("Sale is not must be empty");
		}
		return sales.stream().collect(Collectors.
				groupingBy(Sale::getCategory,
						Collectors.collectingAndThen(
								Collectors.toList(), revenueList -> {
									double totalRevenue = revenueList.stream().mapToDouble(sale-> sale.getUnitsSold() * sale.getUnitPrice()).sum();
									List<String> productNames = revenueList.stream().map(Sale::getProductName).distinct().collect(Collectors.toList());
											
											return new CategorySummary(totalRevenue,productNames);
									
								})));
	}

}
