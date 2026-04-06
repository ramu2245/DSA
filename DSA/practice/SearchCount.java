package com.codegnan.practice;

public class SearchCount {
		public static void main(String[] args) {
			int arr[] = {5,7,9,3,8,9};
			int target = 9;
			int count =0;
			for(int i =0; i<arr.length; i++) {
				if(arr[i] == target) {
					count++;
					System.out.println("Target " + target + " found at index " + i);
				}
			
			}
			System.out.println("Target "+ target + " occurs "+ count + " times");
		}

	}



