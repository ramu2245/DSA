package com.codegnan.practice;

public class SearchNum {
	public static void main(String[] args) {
		int arr[] = {5,7,9,3,8};
		int target = 9;
		for(int i =0; i<arr.length; i++) {
			if(arr[i] == target) {
				System.out.println("Target " + target + " found at index " + i);
			}
		
		}
	}

}
