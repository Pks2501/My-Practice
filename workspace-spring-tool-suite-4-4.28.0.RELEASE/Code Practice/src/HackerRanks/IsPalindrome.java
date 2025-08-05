package HackerRanks;

public class IsPalindrome {
	
	public static void main(String[] args) {
		String s = "A man, a plan, a canal: Panaa";
		System.out.println(toCheckPalindrome(s)); 
	}

	public static boolean toCheckPalindrome(String s) {
		if(s == null) {
			return false;
		}
		
		StringBuilder sb = new StringBuilder();
		for(char c : s.toLowerCase().toCharArray()) {
			if(Character.isLetterOrDigit(c)) {
				sb.append(c);
			}
			System.out.println(sb);
		}
		
		int left =0,right = sb.length()-1;
		while(left<right) {
			System.out.println(sb.charAt(left));
			System.out.println(sb.charAt(right));
			if(sb.charAt(left)!=(sb.charAt(right))) {
				return false;
			}
			left++;
			right--;
		}
		
		return true;
		
		
	}

}
