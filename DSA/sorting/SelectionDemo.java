package com.codegnan.sorting;


public class SelectionDemo {
	
	public static  void selectionSort(int arr[], int n){
		
		for (int i =0; i<n; i++) {
			int minIndex= i;
			for(int j =i+1; j<n; j++) {
			if( arr[j]< arr[minIndex]) {
				minIndex = j;
				}
			}
			int temp = arr[i];
			arr[i] = arr[minIndex];
			arr[minIndex] =temp;
			
			
		}
		
		
	}
	public static void main(String[] args) {
		int arr[] = {57,64,72,9,16};
		int n = arr.length;
		SelectionDemo.selectionSort(arr, n);
		for(int i =0; i<n; i++) {
			System.out.print(arr[i]+ " ");
		}
		
		
		
	}

}
