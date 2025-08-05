package LeetPractice270525;

import java.util.List;

public class CategorySummary {
	private final double totalRevenue;
	private final List<String> productNames;
	
	public CategorySummary(double totalRevenue,List<String> productNames) {
		this.totalRevenue = totalRevenue;
		this.productNames = List.copyOf(productNames);
	}
	
	  public double getTotalRevenue() {
	        return totalRevenue;
	    }

	    public List<String> getProductNames() {
	        return productNames;
	    }

	    @Override
	    public String toString() {
	        return "CategorySummary{" +
	                "totalRevenue=" + totalRevenue +
	                ", productNames=" + productNames +
	                '}';
	    }

}
