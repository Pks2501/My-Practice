package LamdaExpressions;

import java.util.function.Function;

public class LambPractice1 {
	
	public static void main(String[] args) {
		Function<Integer,String> square = x -> (x % 2 == 0) ? "Even":"Odd";
		System.out.println(square.apply(4));
		
	}

}
