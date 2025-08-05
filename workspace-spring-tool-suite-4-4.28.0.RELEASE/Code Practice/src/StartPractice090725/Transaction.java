package StartPractice090725;

import java.time.LocalDate;

public class Transaction {
	String transactionId;
    String customerId;
    double amount;
    LocalDate date;
	public Transaction(String transactionId, String customerId, double amount, LocalDate date) {
		this.transactionId = transactionId;
		this.customerId = customerId;
		this.amount = amount;
		this.date = date;
	}
	public Transaction(String string, double d, LocalDate minusDays) {
		// TODO Auto-generated constructor stub
	}
	public String getTransactionId() {
		return transactionId;
	}
	public void setTransactionId(String transactionId) {
		this.transactionId = transactionId;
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
	public LocalDate getDate() {
		return date;
	}
	public void setDate(LocalDate date) {
		this.date = date;
	}

}
