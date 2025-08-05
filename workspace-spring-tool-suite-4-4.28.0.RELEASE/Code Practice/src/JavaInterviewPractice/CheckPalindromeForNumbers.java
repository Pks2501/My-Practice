package JavaInterviewPractice;

public class CheckPalindromeForNumbers {
	
	public static void main(String[] args) {
		int ir = 121;
		
		System.out.println(checkPalindrome(ir));
	}

	private static boolean checkPalindrome(int ir) {
		int original = ir, reversed = 0;
		while(ir>0) {
			int digit = ir%10;
			reversed = reversed*10 + digit;
			ir /=10;
			System.out.println("Ir : " + ir) ;
			
		}
			
		return original == reversed;
		
		
	}

}

