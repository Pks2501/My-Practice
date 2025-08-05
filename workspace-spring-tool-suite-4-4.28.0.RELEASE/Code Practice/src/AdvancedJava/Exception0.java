package AdvancedJava;

import java.util.Scanner;

public class Exception0 {
	
	public static void main(String[] args) {
		Scanner scn = new Scanner(System.in);
		int n = scn.nextInt();
		System.out.println("Whats n :" + n);
		System.out.println("Dividing this number in 0");
		try {
			System.out.println(n/0);
		}catch (ArithmeticException e) {
			System.out.println("Arithmetic exception executed");
		}finally {
		System.out.println("Program completed");
		}
	}
	

}
