package com.codegnan.strings;

public class plaindromedemopractice {
	public static void main(String[] args) {
		String s = "Was it a car or a cat I saw?";
		int left =0;
		int right= s.length()-1;
		while(left<right) {
			if(!Character.isLetterOrDigit(left)) {
				left++;
				
			}else if (!Character.isLetterOrDigit(right)) {
				right++;
			}else {
				if(Character.toLowerCase(left) != Character.toLowerCase(right)) {
					System.out.println("Not a Plaindrome");
					return;
				}
				right--;
				left++;
			}
		}
		System.out.println("Plaindrome");	
	}
	


}
