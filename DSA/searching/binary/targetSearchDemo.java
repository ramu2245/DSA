package com.codegnan.searching.binary;

public class targetSearchDemo {
	public static void main(String[] args) {
		int nums[] = {3,7,8,9,11,14};
		int target =9;
		int low =0;
		int high = nums.length-1;
		while( low<=high) {
			int mid = (low+high)/2;
			if(nums[mid] == target) {
				System.out.println("target found at index "+ mid);
				return;
				
			}else if(nums[mid] >target) {
				high= mid-1; 
			}else if(nums[mid]< target) {
				low = mid+1;
			}
		}
		System.out.println("target not found");
	}

}
