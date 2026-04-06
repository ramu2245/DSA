package com.codegnan.searching;

public class FindStringarray {
	public static void main(String[] args) {
		String arr []= {"ram", "gopi", "raj", "somu", "sri"};
		
		String target = "sri";
		int  n = arr.length;
		int index =-1;
		for(int i =0; i<n; i++) {
			if (arr[i]== target) {
				index = i;
				break;
				
			}
		}
		if(index !=-1) {
			System.out.println("Element found at " + index);
		}
		else {
			System.out.println("Element not found	");
		}
		
	}

}
