package Java8Features;

public interface DefaultMethodInterface {
	
	void deposit(double amount);
	
	default void showBalance() {
		System.out.println("Fetching balance...");
	}

}
