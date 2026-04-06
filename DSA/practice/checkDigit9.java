package com.codegnan.practice;

import java.util.Scanner;

public class checkDigit9 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number");
		int num = sc.nextInt();
		int target = 9;
		int count =0;
		while(num>0) {
			int digit  = num%10;
			if (digit == target) {
				count +=1;
			}
			num = num/10;
		}
		System.out.println( target +" is found for " + count + " times");

	}

}
