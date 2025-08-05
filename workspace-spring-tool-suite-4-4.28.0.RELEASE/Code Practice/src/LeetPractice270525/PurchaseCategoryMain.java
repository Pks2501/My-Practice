package LeetPractice270525;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class PurchaseCategoryMain {
	
	public static void main(String[] args) {
		List<Purchase> items = Arrays.asList(new Purchase("Alice", "Books", 120.0),
				new Purchase("Alice", "Electronics", 230.5),  //Alice -> 120.0+230.5+70.0=420.5 bob ->50.0+30.0=80.0
				new Purchase("Bob", "Books", 50.0),
				new Purchase("Bob", "Books", 30.0),
				new Purchase("Alice", "Books", 70.0));
		
		Map<String,CustomerSummary> result = getCustomerPurchaseSummary(items);
		result.forEach((customer, summary) ->
        System.out.println(customer + " -> " + summary));
	}

	private static Map<String, CustomerSummary> getCustomerPurchaseSummary(List<Purchase> items) {
		if(items==null||items.isEmpty()) {
			throw new IllegalArgumentException("Items should not be null");
		}
		return items.stream()
				.collect(Collectors.groupingBy(
						Purchase::getCustomerName,
						Collectors.collectingAndThen(Collectors.toList(), itemsList -> {
			double amountSpent = itemsList.stream()
					.mapToDouble(Purchase::getAmountSpent)
					.sum();
			
			Set<String> productCategory = itemsList.stream()
					.map(Purchase::getProductCategory)
					.collect(Collectors.toSet());
			
			return new CustomerSummary(amountSpent,productCategory);
		})
					));
	}

}
