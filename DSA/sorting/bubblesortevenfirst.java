package com.codegnan.sorting;

public class bubblesortevenfirst {
	public void bubblesort(int arr[]) {
		for(int i =0; i< arr.length;i++) {
			for(int j=0; j<arr.length-i-1; j++) {
				if(arr[j]%2 > arr[j+1]%2) {
					int temp =arr[j];
					arr[j]= arr[j+1];
					arr[j+1]= temp;
					
				}
				
				
//				if(arr[j]%2==0) {
//					if (arr[j]> arr[j+1]) {
//					int temp =arr[j];
//					arr[j]= arr[j+1];
//					arr[j+1]= temp;
//					}
//			
//				}
//				else if(arr[j]%2 != 0) {
//					if(arr[j]> arr[j+1]) {
//					int temp =arr[j];
//					arr[j]= arr[j+1];
//					arr[j+1]= temp;
//					}
//			}
		}
		}
		
		for(int i =0; i<arr.length; i++) {
			System.out.print(arr[i]+ " ");
		}
		
	}
	public static void main(String[] args) {
		int arr[]= {23,45,56,4,79,277,93};
		bubblesortevenfirst obj = new bubblesortevenfirst();
		obj.bubblesort(arr);
	}

}
