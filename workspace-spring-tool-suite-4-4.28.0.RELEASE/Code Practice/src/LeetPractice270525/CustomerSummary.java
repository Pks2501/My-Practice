package LeetPractice270525;

import java.util.Set;

public class CustomerSummary {
	private final double totalAmountSpent;
    private final Set<String> productCategories;

    public CustomerSummary(double totalAmountSpent, Set<String> productCategories) {
        this.totalAmountSpent = totalAmountSpent;
        this.productCategories = Set.copyOf(productCategories); // ensures immutability
    }

    public double getTotalAmountSpent() {
        return totalAmountSpent;
    }

    public Set<String> getProductCategories() {
        return productCategories;
    }

    @Override
    public String toString() {
        return "CustomerSummary{" +
                "totalAmountSpent=" + totalAmountSpent +
                ", productCategories=" + productCategories +
                '}';
    }

}
