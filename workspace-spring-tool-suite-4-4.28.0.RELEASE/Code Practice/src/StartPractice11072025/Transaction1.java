package StartPractice11072025;

import java.time.LocalDate;

public class Transaction1 {
	private String customerId;
	private String transactionType; // "CREDIT" or "DEBIT"
	private double amount;
	private LocalDate transactionDate;

	public String getCustomerId() {
		return customerId;
	}

	public void setCustomerId(String customerId) {
		this.customerId = customerId;
	}

	public String getTransactionType() {
		return transactionType;
	}

	public void setTransactionType(String transactionType) {
		this.transactionType = transactionType;
	}

	public double getAmount() {
		return amount;
	}

	public void setAmount(double amount) {
		this.amount = amount;
	}

	public LocalDate getTransactionDate() {
		return transactionDate;
	}

	public void setTransactionDate(LocalDate transactionDate) {
		this.transactionDate = transactionDate;
	}

	public Transaction1(String customerId, String transactionType, double amount, LocalDate transactionDate) {
		super();
		this.customerId = customerId;
		this.transactionType = transactionType;
		this.amount = amount;
		this.transactionDate = transactionDate;
	}

}
