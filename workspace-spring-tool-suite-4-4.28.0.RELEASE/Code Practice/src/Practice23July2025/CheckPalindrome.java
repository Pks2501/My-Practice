package Practice23July2025;

import java.util.Arrays;
import java.util.stream.Collectors;

public class CheckPalindrome {
	public static void main(String[] args) {
		String input = "A man, a plan, a canal: Panama";
		boolean output = getCheckPalindrome(input);
		System.out.println(output);
	}

	private static boolean getCheckPalindrome(String input) {
		   // Remove non-alphanumeric characters and convert to lowercase
	    String filtered = input.chars()
	        .filter(Character::isLetterOrDigit)
	        .mapToObj(c -> String.valueOf((char) c))
	        .collect(Collectors.joining())
	        .toLowerCase();

	    // Reverse the filtered string
	    String reversed = new StringBuilder(filtered).reverse().toString();

	    // Check if original filtered string equals reversed string
	    return filtered.equals(reversed);
	}

}
