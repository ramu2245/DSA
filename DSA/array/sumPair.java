package com.codegnan.array;

public class sumPair {
	public static void main(String[] args) {
		int arr[]= { 2,5,6,7,9,3};
		int n = arr.length;
		int target = 12;
		int sum =0;
		for(int i =0; i <n ;i++) {
			int temp = arr[i];
			for(int j =i+1; j<n; j++) {	
				sum = temp +arr[j];
				if(target == sum) {
					System.out.println(arr[i] + " "+ arr[j]);
				}
			}
		}
	}
}


// time complexity : n^2