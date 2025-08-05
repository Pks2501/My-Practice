package JavaInterviewPractice;

public class FindFactorialNumber {
	
	public static void main(String[] args) {
		int n = 5;
		
		System.out.println(findFactorial(5));
	}

	private static long findFactorial(int n) {
		long fact = 1;
		
		for(int i=1;i<=n;i++) {
			fact*=i;
			System.out.println("Temp :" + fact);
		}
		
		return fact;
		
	}

}
