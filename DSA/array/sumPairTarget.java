package com.codegnan.array;

import java.util.Arrays;

public class sumPairTarget {
	public static void main(String args[]) {
		int arr [ ] = {2,7,8,9,5,4};
		Arrays.sort(arr);
		int target =11;
		int left =0 ; 
		int right = arr.length -1;
		
		while(left <right) {
			int sum = arr[left]+ arr[right];
			if(sum == target) {
				System.out.println(arr[left] + " "+ arr[right]);
				left ++;
				right--;
			}
			else if(sum < target) {
				left ++;
			}
			else {
				right--;
			}
		}
		
	}

}
