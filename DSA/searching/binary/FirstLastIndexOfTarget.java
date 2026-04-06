package com.codegnan.searching.binary;

public class FirstLastIndexOfTarget {
	public static void main(String[] args) {
		int nums []= {5,7,7,8,8,10};
		int target =8
				;
		int low = 0;
		int high = nums.length-1;
		while(low<=high) {
			int mid = (low+high)/2;
			if(nums[mid] == target) {
				System.out.println("last index "+ mid );
				if(nums[mid-1]== target) {
					System.out.println(""
							+ "first index "+(mid -1));		
				}
				return;
				
			}else if(nums[mid] >target) {
				high= mid-1; 
			}else if(nums[mid]< target) {
				low = mid+1;
			}
		}
		
		
		
		System.out.println("not found");
	}

}
