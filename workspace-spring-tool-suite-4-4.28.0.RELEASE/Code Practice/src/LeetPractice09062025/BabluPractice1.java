package LeetPractice09062025;

import java.util.Scanner;

public class BabluPractice1 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);	
		System.out.println("Enter your First Number....");
		int a = sc.nextInt();
		System.out.println("Type Your Second Number " );
		int b = sc.nextInt();
		System.out.println("Type Your Third Number " );
		int c = sc.nextInt();
		System.out.println("You will get the Final Result " );
		int result = getBigNumber(a,b,c);
		System.out.println("Result of Big Number : " + result);
	}

	private static int getBigNumber(int a, int b, int c) {
		int big = 0;
		if(a>=b && a>=c) {
			big = a;
		}else if(b>=a && b>=c) {
			big = b;
		}else {
			big = c;
		}
		return big;
	}

}
