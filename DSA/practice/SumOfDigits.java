package com.codegnan.practice;
import java.util.Scanner;

public class SumOfDigits {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number");
		int num = sc.nextInt();
		int sum =0;
		if(num<0) {
			num = -num;
		}
		else {
			
		}
		while(num >0) {
			sum = num%10 + sum;
			num = num/10;
		}
		
		System.out.println(sum);
		
	}

}
