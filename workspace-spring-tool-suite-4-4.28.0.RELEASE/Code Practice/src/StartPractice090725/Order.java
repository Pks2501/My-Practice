package StartPractice090725;

import java.time.LocalDate;

public class Order {
	private String orderId;
	private String customerId;
    private double amount;
    private LocalDate orderDate;
    
    public Order(String orderId, String customerId, double amount, LocalDate orderDate) {
		this.orderId = orderId;
		this.customerId = customerId;
		this.amount = amount;
		this.orderDate = orderDate;
	}

	public String getOrderId() {
		return orderId;
	}

	public void setOrderId(String orderId) {
		this.orderId = orderId;
	}

	public String getCustomerId() {
		return customerId;
	}

	public void setCustomerId(String customerId) {
		this.customerId = customerId;
	}

	public double getAmount() {
		return amount;
	}

	public void setAmount(double amount) {
		this.amount = amount;
	}

	public LocalDate getOrderDate() {
		return orderDate;
	}

	public void setOrderDate(LocalDate orderDate) {
		this.orderDate = orderDate;
	}

}
