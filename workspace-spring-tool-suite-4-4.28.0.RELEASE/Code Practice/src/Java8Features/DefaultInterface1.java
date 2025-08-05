package Java8Features;

public class DefaultInterface1 implements DefaultMethodInterface {
	
	private double balance = 5000;

	@Override
	public void deposit(double amount) {
		balance+=amount;
		System.out.println("Deposited: " + amount + ", balace") ;
	}
	
	public void showBalance() {
		System.out.println("Your balance is :" + balance);
	}

}
