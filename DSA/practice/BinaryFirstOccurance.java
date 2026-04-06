package com.codegnan.practice;

public class BinaryFirstOccurance {
	public static void main(String[] args) {
		int arr [ ]= {1,2,2,2,3,3};
		int target =2;
		int ans=0;
		int low= 0;
		int high = arr.length-1;
		while(high>=low) {
			int mid = (low+high)/2;
			if(arr[mid]== target ) {
				ans = mid;
				high = mid-1;
			}else if(arr[mid]> target) {
				high = mid -1;
			}else {
				low = mid+1;
			}
			
		}
		System.out.println(ans);
	
	}

}
