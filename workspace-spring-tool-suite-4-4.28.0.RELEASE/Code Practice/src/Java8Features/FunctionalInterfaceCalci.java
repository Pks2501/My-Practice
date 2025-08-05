package Java8Features;

@FunctionalInterface
public interface FunctionalInterfaceCalci {
	
	int operator(int a , int b);
	
	default void run() {
		System.out.println("This is default method");
	}

}
