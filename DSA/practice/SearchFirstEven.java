package com.codegnan.practice;

public class SearchFirstEven {
	public static void main(String[] args) {
		int arr []= {1,3,41,63,5};
		for(int num: arr) {
			if(num%2==0) {
				System.out.println("First even Num "+  num);
				return;
			}
		}
		System.out.println("Even number is not present");
	}

}
