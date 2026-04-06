package com.codegnan.sorting;

public class lastnumberbubblesort {
	
	public void lastDigitSort(int arr[]) {
		for(int i = 0; i< arr.length; i++) {
			for(int j=0; j<arr.length-i-1; j++) {
				if(arr[j]%10 > arr[j+1]%10 || arr[j]%10 == arr[j+1]%10 && arr[j]> arr[j+1]) {
					int temp = arr[j];
					arr[j]= arr[j+1];
					arr[j+1]= temp;
				}
			}
		}
		for(int i =0; i<arr.length; i++) {
			System.out.print(arr[i]+ " ");
		}
		
	}
	public static void main(String[] args) {
		int arr[]= {43,78,91,95,85};
		lastnumberbubblesort obj = new lastnumberbubblesort();
		obj.lastDigitSort(arr);
	}

}
