package com.codegnan.subarraypractice;

//max sum of fixed window

public class maxsum {
	public int subarray(int arr[], int k) {
		if(arr.length<k) {
			return 0;
		}else {
			int maxSum= 0;
			int windowsum =0;
			//intial window
			for(int i =0; i<k; i++) {
				windowsum += arr[i];
			}
			maxSum = windowsum;
			
			for(int i=k ; i<arr.length;i++) {
				windowsum += arr[i];
				windowsum -= arr[i-k];
				maxSum = Math.max(windowsum, maxSum);
			}
			return maxSum;
		}
		
	}
	public static void main(String[] args) {
		int arr[] = {1,2,7,9,1,1,4};
		int k =3;
		maxsum obj = new maxsum();
		int sum =obj.subarray(arr, k);
		System.out.println(sum);
		
	}

}
