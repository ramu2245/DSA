package com.codegnan.practice;

public class SubarrayTarget {
	
	public static int minLength(int arr[], int target) {
	  int minLen = Integer.MAX_VALUE;
			
			for(int i =0; i<arr.length; i++) {
				int sum =0;
	
				for(int j =0; j<arr.length; j++) {
					sum = sum+ arr[j];
					if(sum>=target) {
						minLen = Math.min(minLen, j-i+1);
						break;
					}
							
				}
			}
			return minLen ==Integer.MAX_VALUE?0:minLen;
			

	}
	public static void main(String[] args) {
		int arr [] = { 2,3,1,2,4,3};
		int target =7;
		System.out.println(SubarrayTarget.minLength(arr, 7));
		
		
	}

}
