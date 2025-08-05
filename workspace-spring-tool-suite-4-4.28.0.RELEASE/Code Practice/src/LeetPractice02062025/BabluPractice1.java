package LeetPractice02062025;

import java.util.Scanner;

public class BabluPractice1 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);	
		System.out.println("Enter your First Letter....");
		int a = sc.nextInt();
		System.out.println("Find Odd or Even Number " + a);
		System.out.println("Final Result ----> "   + oddOrevenNumber(a));

	}

	private static String oddOrevenNumber(int a) {
		if(a%2==0) {
			return "evenNumber";
		}
		return "oddNumber";
	}

}
