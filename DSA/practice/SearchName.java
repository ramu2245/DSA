package com.codegnan.practice;

public class SearchName {
	public static void main(String[] args) {
		String srr[]= {"ramu", "raju", "surya", "satish"};
		String target = "surya";
		for(int i   =0 ; i<srr.length; i++) {
			if(srr[i] == target) {
				System.out.println("Target "+ target+ " fount at index "+ i);
			}
			
		}
		
	}

}
