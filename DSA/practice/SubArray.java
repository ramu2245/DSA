package com.codegnan.practice;

public class SubArray {
	public static void main(String[] args) {
		int arr[]= {2,1,1,5,3,4};
		int k =3;
		int max= Integer.MIN_VALUE;
		for(int i=0;i <=arr.length-k; i++) {
			int sum  =0;
			for(int j =i; j<k+i;j++) {
				sum +=arr[j];				
			}	
			max = Math.max(max, sum);
		}
		System.out.println(max);
		
		
	}

}
