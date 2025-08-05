package Java8Features;

public class FunctionalInterfaceCalci2 {
	 public static void main(String[] args) {
		  FunctionalInterfaceCalci addition = (a,b) -> a+b;
		  FunctionalInterfaceCalci multiply = (a,b) -> a*b;
		  
		  System.out.println("Addition :" + addition.operator(5, 30));
		  System.out.println("Multiply :" + multiply.operator(5, 5));
		 // System.out.println("Default :" + fc.run);
	}
	
}
