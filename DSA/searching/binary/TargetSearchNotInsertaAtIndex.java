package com.codegnan.searching.binary;

public class TargetSearchNotInsertaAtIndex {
	public static void main(String[] args) {
		int nums[] = {1,3,5,7};
		int  target =4;
		
		int low =0;
		int high = nums.length-1;
		while(low<=high) {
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
		/*for(int i =0; i<nums.length-1; i++) {
			if(nums[i]<target && nums[i+1]>target) {
			System.out.println("target will be placed at index "+ (i+1));
			}
		
		}*/
		System.out.println("target will be place at index "+low);
		
	}
	

}

