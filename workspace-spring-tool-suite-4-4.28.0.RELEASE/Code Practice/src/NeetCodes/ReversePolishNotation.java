package NeetCodes;

import java.util.Stack;

public class ReversePolishNotation {
	
	public static void main(String[] args) {
		String [] a = {"2","6","+","5","/","8","*"};
		String [] b = {"2","6","22","%","*","8","9"};
		
		System.out.println(rpn(a));
	}

	private static int rpn(String[] tokens) {
		
		Stack <Integer> stack = new Stack<>();
		
		for(String token : tokens) {
			
			if(token.equals("*") || token.equals("/") || token.equals("-") || token.equals("+") || token.equals("%")) {
				
				int b = stack.pop();
				int a = stack.pop();
				
				int result = 0;
				
				switch (token) {
				case "*":
					result = a*b;
					break;
					
				case "/":
					result = a/b;
					break;
					
				case "-":
					result = a-b;
					break;
					
				case "+":
					result = a+b;
					break;
					
				case "%":
					result = a%b;
					break;
				}
				
				stack.push(result);
				
			}else {
				stack.push(Integer.parseInt(token));
			}
		}
		
		
		return stack.pop();
	}

}
