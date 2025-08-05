package JavaInterviewPractice;

public class CheckStringPalindrome {
	
	public static void main(String[] args) {
		String str = "madam";
		
		isPalindrome(str);
		System.out.println(isPalindrome(str));
	}

	private static boolean isPalindrome(String str) {
		
		String checkPalindrome = new StringBuilder(str).reverse().toString();
		return str.equalsIgnoreCase(checkPalindrome);
		
	}

}
