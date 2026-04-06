package com.codegnan.searching.binary;

import java.util.Arrays;

public class targetSearch {
	public static void main(String[] args) {
		int arr []= {7,8,6,9,3,2};
		Arrays.sort(arr);
		int n = arr.length;
		int target = 1;
		int low = 0;
		int high = n-1;
		
		while(low<=high) {
			int mid =(low+high)/2;
			if(target == arr[mid]) {
				System.out.println("Target found at " + mid);
				break;
			}else if(target>mid) {
				low = mid +1;
			}else if(target< mid) {
				high = mid -1;
			}
			
			
		}
		
		System.out.println("Not found");
	}
	

}
