package com.codegnan.practice;

import java.util.Scanner;

public class Primecheckbool {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number");
		int n = sc.nextInt();
		Primecheckbool  obj = new Primecheckbool();
		boolean result = obj.isPrime(n);
		
		
		
	}
	
	public boolean isPrime(int n) {
		
		if(n <=1) {
			return false;
				
		}else
		{
			
		}
		for(int i =2; i<n; i++) {
		 if(n%i ==0) {
			 return false;	 
		 }else {
			 
		 }
		}
		return true;
	}
	

}
