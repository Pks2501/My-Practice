package OopsConcept;

public class Encaps {

	private double bankBalance = 20000; // prevents direct access because of sensitive data

	public void deposit(double amount) {
		if (amount > 0) {
			bankBalance += amount; // bankBalance = bankBalance+amount
			System.out.println("Deposited :" + amount);
		}
	}

	public double getBankBalance() { // access via public method
		return bankBalance;

	}
}
