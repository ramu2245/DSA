package com.codegnan.practice;

public class BinarySearchNum {
	public static void main(String[] args) {
		int arr[] = {10,20,30,40,50,60};
		int target = 65;
		int low = 0;
		int high = arr.length-1;
		while(low<=high) {
			int mid = (low+high)/2;
			if(arr[mid] == target) {
				System.out.println("Traget found at index "+ mid);
				return;
			}
			else if(arr[mid]> target) {
				high = mid -1;
			}
			else if(arr[mid]< target) {
				low = mid +1;
			}
		}
		System.out.println("Target Not found");
	
	}

}
