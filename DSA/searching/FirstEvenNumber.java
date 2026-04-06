package com.codegnan.searching;

public class FirstEvenNumber {
	public static void main(String[] args) {
		int arr[]= {5,3,7,1,9};
		int n = arr.length;
		
		for(int i = 0 ; i<n; i++) {
			if(arr[i]%2==0) {
				System.out.println("Even Number found at index " + i);
				break;
				
			}

		}
		System.out.println("Not found");

	}

}
