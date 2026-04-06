package com.codegnan.array;

public class palindormeArray {
	public static void main(String[] args) {
		String s = "mango";
		char [] letters = s.toCharArray();
		
		int right = letters.length -1;
		int left = 0;
		boolean check = true;
		while(left < right) {
			if(letters[left ]!= letters[right]) {
				check = false;
				break;
			}
			else {
				left ++;
				right--;
			}
		}
		
		if(check) {
			System.out.println("palindrome");
			
		}
		else {
			System.out.println("Not Palindrome");
		}
	}
	
	
}
