package com.codegnan.sorting;

public class BubblesDemolength {
	
	public void bubbleSort(String arr[]){
		for(int i =0; i<arr.length; i++) {
			for(int j = 0; j<arr.length-i-1; j++) {
				if(arr[j].length() > arr[j+1].length()) {
					String temp = arr[j];
					arr[j] = arr[j+1];
					arr[j+1]= temp;
					
					
				}
				
			}
		}
		for(int i =0; i<arr.length; i++) {
			System.out.print(arr[i]+ " ");
		}
		
		
	}
	
	public static void main(String[] args) {
		String arr[] = {"ramu", "bahubali","bahubaai", "devasenaaa","kattappa"};
		BubblesDemolength obj = new BubblesDemolength();
		obj.bubbleSort(arr);

	}
}
