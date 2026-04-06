package com.codegnan.practice;

import java.util.Scanner;

public class PrimeCheck {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number");
		int num = sc.nextInt();
		for(int i=2; i<num ; i++) {
			if(num % i == 0) {
				System.out.println("The number you entered is not a prime number");
				
			}
			else {
				System.out.println(" The number you  entered is prime Number");
				
			}
		}
		
	}
	

}
