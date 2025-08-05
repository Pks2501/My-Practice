package LeetPractice270525;

public class Sale {
	private final String productName;
	private final String category ;
	private final int unitsSold ;
	private final double unitPrice ;

	
	public Sale(String productName,String category,int unitsSold,double unitPrice) {
		this.productName=productName;
		this.category=category;
		this.unitsSold = unitsSold;
		this.unitPrice = unitPrice;
	}


	public String getProductName() {
		return productName;
	}


	public String getCategory() {
		return category;
	}


	public int getUnitsSold() {
		return unitsSold;
	}


	public double getUnitPrice() {
		return unitPrice;
	}
	
}
