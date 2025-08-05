package StartPractice11072025;

import java.time.LocalDate;

public class Transaction {
	  private String customerId;
	    private double amount;
	    private LocalDate transactionDate;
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
		public LocalDate getTransactionDate() {
			return transactionDate;
		}
		public void setTransactionDate(LocalDate transactionDate) {
			this.transactionDate = transactionDate;
		}
		public Transaction(String customerId, double amount, LocalDate transactionDate) {
			this.customerId = customerId;
			this.amount = amount;
			this.transactionDate = transactionDate;
		}

}
