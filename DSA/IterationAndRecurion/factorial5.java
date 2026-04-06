package com.codegnan.IterationAndRecurion;

public class factorial5 {
	public static void facto(int n) {
		int fact =1;
		for(int i =1; i<=n ;i++) {
			fact = fact * i;
		}
		System.out.println(fact);
		
		
	}
	
	public static void main(String[] args) {
		facto(5);
		
		
	}

}
