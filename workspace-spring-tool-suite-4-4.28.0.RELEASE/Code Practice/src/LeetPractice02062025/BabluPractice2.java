package LeetPractice02062025;

import java.util.Scanner;
import java.util.function.Function;
import java.util.stream.Collectors;

public class BabluPractice2 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your Input ::::");
		String input = sc.next();
		System.out.println("Your Input :::: " + input);
		System.out.println("Final Result ----> "   + getReverseString(input));

	}

	private static String getReverseString(String input) {
		StringBuffer sc = new StringBuffer(input);
		return sc.reverse().toString();
				
				//input.chars()
				//.mapToObj(c -> (char) c)
				//.map(c -> c.toLowerCase(c))
				//.collect(Function.identity())
				
	}
	

}
