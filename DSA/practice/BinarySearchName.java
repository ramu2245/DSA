package com.codegnan.practice;

import java.util.Arrays;

public class BinarySearchName {
	public static void main(String[] args) {
		String arr[] = {"ramu", "rajesh", "mani", "kanna"};
		Arrays.sort(arr);
		String target = "kanna";
		int low =0;
		
		int high = arr.length-1;
		while(low<=high) {
			int mid = (low+high)/2;
			
			int cmp = arr[mid].compareTo(target);
			if(cmp ==0) {
				System.out.println("Taregt found at "  + mid);
				return;	
			}
			else if(cmp >0){
				high = mid-1;
							
			}
			else {
				
				low = mid+1;
			}
		}
		System.out.println("not found");
		
	}

}
