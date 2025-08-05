package LeetPractice270525;

public class Purchase {
	private final String customerName ;
	private final String productCategory ;
	private final double amountSpent ;
	
	public Purchase(String customerName,String productCategory,double amountSpent) {
		this.customerName=customerName;
		this.productCategory=productCategory;
		this.amountSpent= amountSpent;
	}

	public String getCustomerName() {
		return customerName;
	}

	public String getProductCategory() {
		return productCategory;
	}

	public double getAmountSpent() {
		return amountSpent;
	}

}
