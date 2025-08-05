package LeetPractice02062025;

public class Transaction {
	   String customerId;
	    double amount;

	    public Transaction(String customerId, double amount) {
	        this.customerId = customerId;
	        this.amount = amount;
	    }

	    public String getCustomerId() {
	        return customerId;
	    }

	    public double getAmount() {
	        return amount;
	    }

}
