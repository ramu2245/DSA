package com.codegnan.practice;

import java.util.Scanner;

public class ArmStrong {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a three digit number");
		int num = sc.nextInt();	
		int original =num;
		int sum =0;
		
		while(num>0) {
			int d = num %10;
			sum = sum +(d*d*d);
			num = num/10;
			
		}
		if(sum == original) {
			System.out.println("Number is ArmStrong Number");
		}else {
			System.out.println("Number is not Armstrong Number");
		}
		
		
	}

}
